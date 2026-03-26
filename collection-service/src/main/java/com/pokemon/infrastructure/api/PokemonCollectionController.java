package com.pokemon.infrastructure.api;

import com.pokemon.application.dto.CapturePokemonRequest;
import com.pokemon.application.dto.TrainerResponse;
import com.pokemon.domain.model.PokemonCollection;
import com.pokemon.domain.model.PokemonStats;
import com.pokemon.domain.service.TrainerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trainers/{trainerId}/pokemon")
public class PokemonCollectionController {

    private static final Logger log = LoggerFactory.getLogger(PokemonCollectionController.class);
    private final TrainerService trainerService;

    public PokemonCollectionController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @PostMapping
    public ResponseEntity<TrainerResponse.PokemonSummaryResponse> capturePokemon(
            @PathVariable UUID trainerId,
            @Valid @RequestBody CapturePokemonRequest request) {
        log.info("Capturando Pokémon {} para el entrenador {}", request.pokemonName(), trainerId);

        PokemonStats stats = new PokemonStats(
            request.stats() != null ? request.stats().hp() : 0,
            request.stats() != null ? request.stats().attack() : 0,
            request.stats() != null ? request.stats().defense() : 0,
            request.stats() != null ? request.stats().specialAttack() : 0,
            request.stats() != null ? request.stats().specialDefense() : 0,
            request.stats() != null ? request.stats().speed() : 0
        );

        PokemonCollection pokemon = PokemonCollection.builder()
                .pokemonId(request.pokemonId())
                .pokemonName(request.pokemonName())
                .baseExperience(request.baseExperience())
                .types(request.types())
                .stats(stats)
                .build();

        PokemonCollection captured = trainerService.addPokemonToTeam(trainerId, pokemon);
        return ResponseEntity.ok(TrainerResponse.PokemonSummaryResponse.fromDomain(captured));
    }

    @DeleteMapping("/{pokemonId}")
    public ResponseEntity<Void> releasePokemon(
            @PathVariable UUID trainerId,
            @PathVariable UUID pokemonId) {
        log.info("Liberando Pokémon {} del entrenador {}", pokemonId, trainerId);
        trainerService.removePokemonFromTeam(trainerId, pokemonId);
        return ResponseEntity.noContent().build();
    }
}
