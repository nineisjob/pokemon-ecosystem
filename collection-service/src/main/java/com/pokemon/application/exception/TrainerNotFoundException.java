package com.pokemon.application.exception;

public class TrainerNotFoundException extends RuntimeException {
    public TrainerNotFoundException(String identifier) {
        super("Entrenador no encontrado: " + identifier);
    }
}
