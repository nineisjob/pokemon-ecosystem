package com.pokemon.domain.repository;

import com.pokemon.domain.model.PokemonCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PokemonCollectionRepository extends JpaRepository<PokemonCollection, UUID> {
}
