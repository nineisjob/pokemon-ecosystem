package com.pokemon.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pokemon_collection")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Integer pokemonId;

    @Column(nullable = false)
    private String pokemonName;

    @Column(nullable = false)
    private Integer baseExperience;

    @ElementCollection
    @CollectionTable(name = "pokemon_types", joinColumns = @JoinColumn(name = "pokemon_collection_id"))
    @Column(name = "type")
    @Builder.Default
    private java.util.List<String> types = new java.util.ArrayList<>();

    @Embedded
    private PokemonStats stats;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id", nullable = false)
    private Trainer trainer;

    @Column(nullable = false, updatable = false)
    private LocalDateTime capturedAt;

    @PrePersist
    protected void onCreate() {
        capturedAt = LocalDateTime.now();
    }
}
