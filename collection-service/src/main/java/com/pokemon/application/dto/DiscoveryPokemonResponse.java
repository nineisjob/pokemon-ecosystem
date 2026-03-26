package com.pokemon.application.dto;

import java.util.List;

public record DiscoveryPokemonResponse(
    Integer id,
    String name,
    Integer baseExperience,
    List<String> types,
    StatsResponse stats
) {
    public record StatsResponse(
        Integer hp,
        Integer attack,
        Integer defense
    ) {
    }
}
