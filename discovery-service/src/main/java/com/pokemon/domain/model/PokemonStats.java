package com.pokemon.domain.model;

public record PokemonStats(
    Integer hp,
    Integer attack,
    Integer defense,
    Integer specialAttack,
    Integer specialDefense,
    Integer speed
) {
}
