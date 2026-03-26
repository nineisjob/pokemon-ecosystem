package com.pokemon.infrastructure.repository;

import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.repository.PokemonRepository;
import com.pokemon.infrastructure.client.PokeApiClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PokemonRepositoryImpl implements PokemonRepository {

    private final PokeApiClient pokeApiClient;

    public PokemonRepositoryImpl(PokeApiClient pokeApiClient) {
        this.pokeApiClient = pokeApiClient;
    }

    @Override
    public Optional<Pokemon> findByName(String name) {
        return pokeApiClient.getPokemonByName(name);
    }

    @Override
    public Optional<Pokemon> findById(Integer id) {
        return pokeApiClient.getPokemonByName(id.toString());
    }

    @Override
    public void save(Pokemon pokemon) {
    }
}
