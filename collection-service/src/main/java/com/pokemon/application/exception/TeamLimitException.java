package com.pokemon.application.exception;

public class TeamLimitException extends RuntimeException {
    public TeamLimitException(int maxPokemon) {
        super("El equipo ha alcanzado el límite máximo de " + maxPokemon + " Pokémon");
    }
}
