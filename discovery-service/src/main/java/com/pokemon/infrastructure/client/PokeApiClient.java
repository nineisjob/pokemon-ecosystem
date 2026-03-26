package com.pokemon.infrastructure.client;

import com.pokemon.application.exception.ExternalApiException;
import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.model.PokemonStats;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class PokeApiClient {

    private static final Logger log = LoggerFactory.getLogger(PokeApiClient.class);
    private final RestClient restClient;

    public PokeApiClient(@Value("${pokeapi.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Cacheable(value = "pokemon", key = "#name", unless = "#result == null")
    public Optional<Pokemon> getPokemonByName(String name) {
        log.debug("Consultando PokeAPI para: {}", name);
        try {
            Map<String, Object> response = restClient.get()
                    .uri("/pokemon/{name}", name.toLowerCase())
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                return Optional.empty();
            }

            Pokemon pokemon = mapToPokemon(response);
            return Optional.of(pokemon);
        } catch (Exception e) {
            log.error("Error al consultar PokeAPI", e);
            throw new ExternalApiException("Error al conectar con PokeAPI", e);
        }
    }

    private Pokemon mapToPokemon(Map<String, Object> response) {
        Integer id = (Integer) response.get("id");
        String name = (String) response.get("name");
        Integer baseExperience = (Integer) response.get("base_experience");

        List<Map<String, Object>> types = (List<Map<String, Object>>) response.get("types");
        List<String> typeNames = types.stream()
                .map(t -> {
                    Map<String, Object> typeInfo = (Map<String, Object>) t.get("type");
                    return (String) typeInfo.get("name");
                })
                .toList();

        List<Map<String, Object>> stats = (List<Map<String, Object>>) response.get("stats");
        PokemonStats pokemonStats = mapToStats(stats);

        return new Pokemon(id, name, baseExperience, typeNames, pokemonStats);
    }

    private PokemonStats mapToStats(List<Map<String, Object>> stats) {
        Integer hp = getStatValue(stats, "hp");
        Integer attack = getStatValue(stats, "attack");
        Integer defense = getStatValue(stats, "defense");
        Integer specialAttack = getStatValue(stats, "special-attack");
        Integer specialDefense = getStatValue(stats, "special-defense");
        Integer speed = getStatValue(stats, "speed");

        return new PokemonStats(hp, attack, defense, specialAttack, specialDefense, speed);
    }

    private Integer getStatValue(List<Map<String, Object>> stats, String statName) {
        return stats.stream()
                .filter(s -> {
                    Map<String, Object> statInfo = (Map<String, Object>) s.get("stat");
                    return statName.equals(statInfo.get("name"));
                })
                .map(s -> (Integer) s.get("base_stat"))
                .findFirst()
                .orElse(0);
    }
}
