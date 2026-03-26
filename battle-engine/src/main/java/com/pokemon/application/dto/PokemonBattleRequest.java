package com.pokemon.application.dto;

import java.util.List;

public record PokemonBattleRequest(
    Integer pokemonId,
    String pokemonName,
    List<String> types,
    StatsRequest stats
) {
    public record StatsRequest(
        Integer attack,
        Integer defense,
        Integer speed
    ) {
    }
}
