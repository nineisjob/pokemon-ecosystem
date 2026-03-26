package com.pokemon.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CapturePokemonRequest(
    @NotNull(message = "El ID del Pokémon es obligatorio")
    Integer pokemonId,

    @NotBlank(message = "El nombre del Pokémon es obligatorio")
    String pokemonName,

    @NotNull(message = "La experiencia base es obligatoria")
    Integer baseExperience,

    @NotNull(message = "Los tipos son obligatorios")
    List<String> types,

    StatsRequest stats
) {
    public record StatsRequest(
        Integer hp,
        Integer attack,
        Integer defense,
        Integer specialAttack,
        Integer specialDefense,
        Integer speed
    ) {
    }
}
