package com.pokemon.domain.model;

import java.util.List;

public record Pokemon(
    Integer id,
    String name,
    Integer baseExperience,
    List<String> types,
    PokemonStats stats
) {
}
