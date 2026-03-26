package com.pokemon.application.exception;

public class BattleValidationException extends RuntimeException {
    public BattleValidationException(String message) {
        super(message);
    }
}
