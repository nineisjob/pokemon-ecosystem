package com.pokemon.application.exception;

public class TrainerAlreadyExistsException extends RuntimeException {
    public TrainerAlreadyExistsException(String field, String value) {
        super("El entrenador ya existe con " + field + ": " + value);
    }
}
