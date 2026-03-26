package com.pokemon.application.dto;

import com.pokemon.domain.model.Pokemon;

public record PokemonResponse(
    Integer id,
    String name,
    Integer baseExperience,
    java.util.List<String> types,
    StatsResponse stats
) {
    public static PokemonResponse fromDomain(Pokemon pokemon) {
        return new PokemonResponse(
            pokemon.id(),
            pokemon.name(),
            pokemon.baseExperience(),
            pokemon.types(),
            StatsResponse.fromDomain(pokemon.stats())
        );
    }

    public record StatsResponse(
        Integer hp,
        Integer attack,
        Integer defense
    ) {
        public static StatsResponse fromDomain(com.pokemon.domain.model.PokemonStats stats) {
            return new StatsResponse(
                stats.hp(),
                stats.attack(),
                stats.defense()
            );
        }
    }
}
