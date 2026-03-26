package com.pokemon.domain.service;

import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.strategy.TypeEffectivenessStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BattleService {

    private static final Logger log = LoggerFactory.getLogger(BattleService.class);
    private final TypeEffectivenessStrategy typeStrategy;

    public BattleService(TypeEffectivenessStrategy typeStrategy) {
        this.typeStrategy = typeStrategy;
    }

    public BattleResult simulateBattle(Pokemon pokemon1, Pokemon pokemon2) {
        log.info("Iniciando batalla: {} vs {}", pokemon1.name(), pokemon2.name());

        BattleLog battleLog = new BattleLog(pokemon1.name(), pokemon2.name());

        double multiplier1 = calculateTypeMultiplier(pokemon1.types(), pokemon2.types());
        double damage1 = calculateDamage(pokemon1.stats().attack(), pokemon2.stats().defense(), multiplier1);

        double multiplier2 = calculateTypeMultiplier(pokemon2.types(), pokemon1.types());
        double damage2 = calculateDamage(pokemon2.stats().attack(), pokemon1.stats().defense(), multiplier2);

        battleLog.addRound(1, pokemon1.name(), damage1, pokemon2.name(), damage2, multiplier1, multiplier2);

        String winner = determineWinner(damage1, damage2, pokemon1, pokemon2);

        battleLog.setWinner(winner);
        log.info("Batalla finalizada. Ganador: {}", winner);

        return new BattleResult(winner, damage1, damage2, multiplier1, multiplier2, battleLog);
    }

    private double calculateTypeMultiplier(java.util.List<String> attackerTypes, java.util.List<String> defenderTypes) {
        double multiplier = 1.0;
        for (String attackerType : attackerTypes) {
            for (String defenderType : defenderTypes) {
                multiplier *= typeStrategy.calculateEffectiveness(attackerType, defenderType);
            }
        }
        return multiplier;
    }

    private double calculateDamage(int attack, int defense, double multiplier) {
        double baseDamage = (attack * multiplier) - defense;
        return Math.max(1, baseDamage);
    }

    private String determineWinner(double damage1, double damage2, Pokemon pokemon1, Pokemon pokemon2) {
        if (damage1 > damage2) {
            return pokemon1.name();
        } else if (damage2 > damage1) {
            return pokemon2.name();
        }

        if (pokemon1.stats().speed() > pokemon2.stats().speed()) {
            return pokemon1.name();
        } else if (pokemon2.stats().speed() > pokemon1.stats().speed()) {
            return pokemon2.name();
        }

        return "Empate";
    }
}
