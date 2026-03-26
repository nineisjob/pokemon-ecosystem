package com.pokemon.infrastructure.api;

import com.pokemon.application.dto.CreateTrainerRequest;
import com.pokemon.application.dto.TrainerResponse;
import com.pokemon.domain.model.Trainer;
import com.pokemon.domain.service.TrainerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trainers")
public class TrainerController {

    private static final Logger log = LoggerFactory.getLogger(TrainerController.class);
    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @PostMapping
    public ResponseEntity<TrainerResponse> createTrainer(@Valid @RequestBody CreateTrainerRequest request) {
        log.info("Creando nuevo entrenador: {}", request.name());
        Trainer trainer = trainerService.createTrainer(request.name(), request.email());
        TrainerResponse response = TrainerResponse.fromDomain(trainer);
        return ResponseEntity.created(URI.create("/api/v1/trainers/" + trainer.getId())).body(response);
    }

    @GetMapping("/{name}")
    public ResponseEntity<TrainerResponse> getTrainerByName(@PathVariable String name) {
        log.info("Buscando entrenador por nombre: {}", name);
        Trainer trainer = trainerService.getTrainerByName(name);
        return ResponseEntity.ok(TrainerResponse.fromDomain(trainer));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable UUID id) {
        log.info("Buscando entrenador por ID: {}", id);
        Trainer trainer = trainerService.getTrainerById(id);
        return ResponseEntity.ok(TrainerResponse.fromDomain(trainer));
    }
}
