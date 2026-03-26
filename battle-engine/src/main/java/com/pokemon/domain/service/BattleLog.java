package com.pokemon.domain.service;

import java.util.ArrayList;
import java.util.List;

public class BattleLog {

    private final String pokemon1Name;
    private final String pokemon2Name;
    private final List<BattleRound> rounds;
    private String winner;

    public BattleLog(String pokemon1Name, String pokemon2Name) {
        this.pokemon1Name = pokemon1Name;
        this.pokemon2Name = pokemon2Name;
        this.rounds = new ArrayList<>();
    }

    public void addRound(int roundNumber, String attacker1, double damage1, String attacker2, double damage2, 
                         double multiplier1, double multiplier2) {
        rounds.add(new BattleRound(roundNumber, attacker1, damage1, attacker2, damage2, multiplier1, multiplier2));
    }

    public String getPokemon1Name() { return pokemon1Name; }
    public String getPokemon2Name() { return pokemon2Name; }
    public List<BattleRound> getRounds() { return rounds; }
    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }

    public record BattleRound(
        int roundNumber,
        String attacker1,
        double damage1,
        String attacker2,
        double damage2,
        double multiplier1,
        double multiplier2
    ) {
    }
}
