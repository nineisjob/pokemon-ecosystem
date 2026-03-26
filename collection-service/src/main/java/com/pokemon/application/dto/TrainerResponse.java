package com.pokemon.application.dto;

import com.pokemon.domain.model.PokemonCollection;
import com.pokemon.domain.model.Trainer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record TrainerResponse(
    UUID id,
    String name,
    String email,
    List<PokemonSummaryResponse> pokemonTeam,
    LocalDateTime createdAt
) {
    public static TrainerResponse fromDomain(Trainer trainer) {
        return new TrainerResponse(
            trainer.getId(),
            trainer.getName(),
            trainer.getEmail(),
            trainer.getPokemonTeam().stream()
                    .map(PokemonSummaryResponse::fromDomain)
                    .collect(Collectors.toList()),
            trainer.getPokemonTeam().isEmpty() ? null : trainer.getPokemonTeam().get(0).getCapturedAt()
        );
    }

    public record PokemonSummaryResponse(
        UUID id,
        Integer pokemonId,
        String pokemonName,
        Integer baseExperience,
        List<String> types
    ) {
        public static PokemonSummaryResponse fromDomain(PokemonCollection pokemon) {
            return new PokemonSummaryResponse(
                pokemon.getId(),
                pokemon.getPokemonId(),
                pokemon.getPokemonName(),
                pokemon.getBaseExperience(),
                pokemon.getTypes()
            );
        }
    }
}
