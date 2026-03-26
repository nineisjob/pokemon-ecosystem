package com.pokemon.domain.service;

import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.repository.PokemonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PokemonService {

    private static final Logger log = LoggerFactory.getLogger(PokemonService.class);
    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    public Optional<Pokemon> getPokemonByName(String name) {
        log.debug("Buscando Pokémon por nombre: {}", name);
        return pokemonRepository.findByName(name.toLowerCase());
    }

    public Optional<Pokemon> getPokemonById(Integer id) {
        log.debug("Buscando Pokémon por ID: {}", id);
        return pokemonRepository.findById(id);
    }
}
