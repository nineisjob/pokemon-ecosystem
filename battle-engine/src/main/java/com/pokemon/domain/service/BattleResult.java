package com.pokemon.domain.service;

public record BattleResult(
    String winner,
    double pokemon1Damage,
    double pokemon2Damage,
    double pokemon1Multiplier,
    double pokemon2Multiplier,
    BattleLog battleLog
) {
}
