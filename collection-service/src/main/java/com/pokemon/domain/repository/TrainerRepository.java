package com.pokemon.domain.repository;

import com.pokemon.domain.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, UUID> {
    Optional<Trainer> findByName(String name);
    Optional<Trainer> findByEmail(String email);
    boolean existsByName(String name);
    boolean existsByEmail(String email);
}
