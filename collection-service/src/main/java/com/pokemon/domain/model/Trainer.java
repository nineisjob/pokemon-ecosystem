package com.pokemon.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "trainers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PokemonCollection> pokemonTeam = new ArrayList<>();

    public void addPokemon(PokemonCollection pokemon) {
        pokemon.setTrainer(this);
        this.pokemonTeam.add(pokemon);
    }

    public void removePokemon(PokemonCollection pokemon) {
        this.pokemonTeam.remove(pokemon);
        pokemon.setTrainer(null);
    }
}
