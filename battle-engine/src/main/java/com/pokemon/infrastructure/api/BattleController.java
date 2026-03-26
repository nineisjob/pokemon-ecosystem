package com.pokemon.infrastructure.api;

import com.pokemon.application.dto.BattleResponse;
import com.pokemon.application.dto.PokemonBattleRequest;
import com.pokemon.domain.model.Pokemon;
import com.pokemon.domain.model.Stats;
import com.pokemon.domain.service.BattleService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/battle")
public class BattleController {

    private static final Logger log = LoggerFactory.getLogger(BattleController.class);
    private final BattleService battleService;

    public BattleController(BattleService battleService) {
        this.battleService = battleService;
    }

    @PostMapping("/simulate")
    public ResponseEntity<BattleResponse> simulateBattle(
            @Valid @RequestBody PokemonBattleRequest pokemon1Request,
            @Valid @RequestBody PokemonBattleRequest pokemon2Request) {
        log.info("Simulando batalla: {} vs {}", pokemon1Request.pokemonName(), pokemon2Request.pokemonName());

        Pokemon pokemon1 = mapToPokemon(pokemon1Request);
        Pokemon pokemon2 = mapToPokemon(pokemon2Request);

        var result = battleService.simulateBattle(pokemon1, pokemon2);
        return ResponseEntity.ok(BattleResponse.fromDomain(result));
    }

    private Pokemon mapToPokemon(PokemonBattleRequest request) {
        Stats stats = new Stats(
            0,
            request.stats() != null ? request.stats().attack() : 0,
            request.stats() != null ? request.stats().defense() : 0,
            0,
            0,
            request.stats() != null ? request.stats().speed() : 0
        );
        return new Pokemon(request.pokemonId(), request.pokemonName(), 0, request.types(), stats);
    }
}
