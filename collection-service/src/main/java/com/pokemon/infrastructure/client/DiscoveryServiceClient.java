package com.pokemon.infrastructure.client;

import com.pokemon.application.dto.DiscoveryPokemonResponse;
import com.pokemon.application.exception.PokemonValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
public class DiscoveryServiceClient {

    private static final Logger log = LoggerFactory.getLogger(DiscoveryServiceClient.class);
    private final RestClient restClient;

    public DiscoveryServiceClient(@Value("${discovery.service.url}") String discoveryUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(discoveryUrl)
                .build();
    }

    public Optional<DiscoveryPokemonResponse> getPokemonByName(String name) {
        log.debug("Consultando Discovery Service para Pokémon: {}", name);
        try {
            DiscoveryPokemonResponse response = restClient.get()
                    .uri("/api/v1/pokemon/{name}", name)
                    .retrieve()
                    .body(DiscoveryPokemonResponse.class);
            return Optional.ofNullable(response);
        } catch (RestClientException e) {
            log.error("Error al consultar Discovery Service", e);
            throw new PokemonValidationException("No se pudo verificar la existencia del Pokémon: " + name);
        }
    }

    public Optional<DiscoveryPokemonResponse> getPokemonById(Integer id) {
        log.debug("Consultando Discovery Service para Pokémon con ID: {}", id);
        try {
            DiscoveryPokemonResponse response = restClient.get()
                    .uri("/api/v1/pokemon/id/{id}", id)
                    .retrieve()
                    .body(DiscoveryPokemonResponse.class);
            return Optional.ofNullable(response);
        } catch (RestClientException e) {
            log.error("Error al consultar Discovery Service", e);
            throw new PokemonValidationException("No se pudo verificar la existencia del Pokémon con ID: " + id);
        }
    }
}
