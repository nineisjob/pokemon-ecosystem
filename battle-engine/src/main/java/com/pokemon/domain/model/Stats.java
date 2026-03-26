package com.pokemon.domain.model;

public record Stats(
    Integer hp,
    Integer attack,
    Integer defense,
    Integer specialAttack,
    Integer specialDefense,
    Integer speed
) {
}
