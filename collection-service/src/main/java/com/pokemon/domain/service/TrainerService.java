package com.pokemon.domain.service;

import com.pokemon.domain.model.PokemonCollection;
import com.pokemon.domain.model.Trainer;
import com.pokemon.domain.repository.PokemonCollectionRepository;
import com.pokemon.domain.repository.TrainerRepository;
import com.pokemon.infrastructure.client.DiscoveryServiceClient;
import com.pokemon.application.exception.TrainerAlreadyExistsException;
import com.pokemon.application.exception.TrainerNotFoundException;
import com.pokemon.application.exception.TeamLimitException;
import com.pokemon.application.exception.PokemonValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class TrainerService {

    private static final Logger log = LoggerFactory.getLogger(TrainerService.class);

    @Value("${trainer.max-pokemon}")
    private int maxPokemonPerTeam;

    private final TrainerRepository trainerRepository;
    private final PokemonCollectionRepository pokemonCollectionRepository;
    private final DiscoveryServiceClient discoveryServiceClient;

    public TrainerService(
            TrainerRepository trainerRepository,
            PokemonCollectionRepository pokemonCollectionRepository,
            DiscoveryServiceClient discoveryServiceClient) {
        this.trainerRepository = trainerRepository;
        this.pokemonCollectionRepository = pokemonCollectionRepository;
        this.discoveryServiceClient = discoveryServiceClient;
    }

    public Trainer createTrainer(String name, String email) {
        log.info("Creando entrenador: {} - {}", name, email);

        if (trainerRepository.existsByName(name)) {
            throw new TrainerAlreadyExistsException("name", name);
        }

        if (trainerRepository.existsByEmail(email)) {
            throw new TrainerAlreadyExistsException("email", email);
        }

        Trainer trainer = Trainer.builder()
                .name(name)
                .email(email)
                .build();

        return trainerRepository.save(trainer);
    }

    public Trainer getTrainerByName(String name) {
        log.debug("Buscando entrenador por nombre: {}", name);
        return trainerRepository.findByName(name)
                .orElseThrow(() -> new TrainerNotFoundException(name));
    }

    public Trainer getTrainerById(UUID id) {
        log.debug("Buscando entrenador por ID: {}", id);
        return trainerRepository.findById(id)
                .orElseThrow(() -> new TrainerNotFoundException(id.toString()));
    }

    public PokemonCollection addPokemonToTeam(UUID trainerId, PokemonCollection pokemon) {
        log.info("Añadiendo Pokémon {} al equipo del entrenador {}", pokemon.getPokemonName(), trainerId);

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new TrainerNotFoundException(trainerId.toString()));

        if (trainer.getPokemonTeam().size() >= maxPokemonPerTeam) {
            throw new TeamLimitException(maxPokemonPerTeam);
        }

        discoveryServiceClient.getPokemonByName(pokemon.getPokemonName())
                .orElseThrow(() -> new PokemonValidationException(
                    "El Pokémon " + pokemon.getPokemonName() + " no existe en el Discovery Service"));

        pokemon.setTrainer(trainer);
        return pokemonCollectionRepository.save(pokemon);
    }

    public void removePokemonFromTeam(UUID trainerId, UUID pokemonId) {
        log.info("Eliminando Pokémon {} del equipo del entrenador {}", pokemonId, trainerId);

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new TrainerNotFoundException(trainerId.toString()));

        PokemonCollection pokemonToRemove = trainer.getPokemonTeam().stream()
                .filter(p -> p.getId().equals(pokemonId))
                .findFirst()
                .orElseThrow(() -> new com.pokemon.application.exception.PokemonNotFoundException(pokemonId.toString()));

        trainer.removePokemon(pokemonToRemove);
        trainerRepository.save(trainer);
    }
}
