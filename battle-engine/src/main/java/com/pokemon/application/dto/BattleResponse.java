package com.pokemon.application.dto;

import com.pokemon.domain.service.BattleResult;

public record BattleResponse(
    String winner,
    double pokemon1Damage,
    double pokemon2Damage,
    double pokemon1Multiplier,
    double pokemon2Multiplier,
    BattleLogResponse battleLog
) {
    public static BattleResponse fromDomain(BattleResult result) {
        return new BattleResponse(
            result.winner(),
            result.pokemon1Damage(),
            result.pokemon2Damage(),
            result.pokemon1Multiplier(),
            result.pokemon2Multiplier(),
            BattleLogResponse.fromDomain(result.battleLog())
        );
    }

    public record BattleLogResponse(
        String pokemon1Name,
        String pokemon2Name,
        java.util.List<BattleRoundResponse> rounds,
        String winner
    ) {
        public static BattleLogResponse fromDomain(com.pokemon.domain.service.BattleLog log) {
            return new BattleLogResponse(
                log.getPokemon1Name(),
                log.getPokemon2Name(),
                log.getRounds().stream()
                        .map(BattleRoundResponse::fromDomain)
                        .toList(),
                log.getWinner()
            );
        }
    }

    public record BattleRoundResponse(
        int roundNumber,
        String attacker1,
        double damage1,
        String attacker2,
        double damage2,
        double multiplier1,
        double multiplier2
    ) {
        public static BattleRoundResponse fromDomain(com.pokemon.domain.service.BattleLog.BattleRound round) {
            return new BattleRoundResponse(
                round.roundNumber(),
                round.attacker1(),
                round.damage1(),
                round.attacker2(),
                round.damage2(),
                round.multiplier1(),
                round.multiplier2()
            );
        }
    }
}
