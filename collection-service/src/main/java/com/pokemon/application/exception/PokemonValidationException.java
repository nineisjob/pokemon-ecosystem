package com.pokemon.application.exception;

public class PokemonValidationException extends RuntimeException {
    public PokemonValidationException(String message) {
        super(message);
    }
}
