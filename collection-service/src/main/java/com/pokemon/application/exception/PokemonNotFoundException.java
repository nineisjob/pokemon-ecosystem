package com.pokemon.application.exception;

public class PokemonNotFoundException extends RuntimeException {
    public PokemonNotFoundException(String identifier) {
        super("Pokémon no encontrado en la colección: " + identifier);
    }
}
