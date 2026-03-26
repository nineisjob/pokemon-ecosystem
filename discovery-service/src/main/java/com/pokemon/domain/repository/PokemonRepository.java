package com.pokemon.domain.repository;

import com.pokemon.domain.model.Pokemon;
import java.util.Optional;

public interface PokemonRepository {
    Optional<Pokemon> findByName(String name);
    Optional<Pokemon> findById(Integer id);
    void save(Pokemon pokemon);
}
