package com.pokemon.infrastructure.api;

import com.pokemon.application.dto.PokemonResponse;
import com.pokemon.application.exception.PokemonNotFoundException;
import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.service.PokemonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pokemon")
public class PokemonController {

    private static final Logger log = LoggerFactory.getLogger(PokemonController.class);
    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/{name}")
    public ResponseEntity<PokemonResponse> getPokemonByName(@PathVariable String name) {
        log.info("Solicitud recibida para Pokémon: {}", name);
        Optional<Pokemon> pokemon = pokemonService.getPokemonByName(name);
        return pokemon.map(PokemonResponse::fromDomain)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new PokemonNotFoundException(name));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<PokemonResponse> getPokemonById(@PathVariable Integer id) {
        log.info("Solicitud recibida para Pokémon con ID: {}", id);
        Optional<Pokemon> pokemon = pokemonService.getPokemonById(id);
        return pokemon.map(PokemonResponse::fromDomain)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new PokemonNotFoundException("ID: " + id));
    }
}
