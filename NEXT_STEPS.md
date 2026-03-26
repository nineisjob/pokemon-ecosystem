# Pokémon Ecosystem

Estructura del proyecto creada exitosamente.

## Estructura de Directorios

```
pokemon-ecosystem/
├── discovery-service/     # Puerto 8080 - PokeAPI + Redis
├── collection-service/    # Puerto 8081 - PostgreSQL + JPA
├── battle-engine/         # Puerto 8082 - Strategy Pattern
├── docker-compose.yml
└── pom.xml
```

## Siguientes Pasos

1. **Iniciar dependencias con Docker:**
   ```bash
   cd pokemon-ecosystem
   docker-compose up redis postgres
   ```

2. **Compilar el proyecto:**
   ```bash
   mvn clean install
   ```

3. **Ejecutar servicios:**
   ```bash
   # Opción A: Docker Compose (todos los servicios)
   docker-compose up --build
   
   # Opción B: Individualmente (desarrollo)
   cd discovery-service && mvn spring-boot:run
   cd collection-service && mvn spring-boot:run
   cd battle-engine && mvn spring-boot:run
   ```

## Endpoints Principales

### Discovery Service (8080)
- `GET /api/v1/pokemon/{name}` - Obtener Pokémon con caché

### Collection Service (8081)
- `POST /api/v1/trainers` - Crear entrenador
- `GET /api/v1/trainers/{name}` - Obtener entrenador
- `POST /api/v1/trainers/{trainerId}/pokemon` - Capturar Pokémon
- `DELETE /api/v1/trainers/{trainerId}/pokemon/{pokemonId}` - Liberar Pokémon

### Battle Engine (8082)
- `POST /api/v1/battle/simulate` - Simular batalla

## Características Implementadas

✅ Clean Architecture (domain, application, infrastructure)
✅ DTOs estrictos con Java Records
✅ Error Handling centralizado con @RestControllerAdvice
✅ Redis caché 24h para Discovery Service
✅ Límite de 6 Pokémon por entrenador
✅ Validación de existencia de Pokémon vía Discovery Service
✅ Pattern Strategy para efectividad de tipos
✅ Cálculo de daño: (Attack × Multiplier) - Defense
✅ Docker Compose para todos los servicios
✅ Resilience4j (Circuit Breaker & Retry)
✅ Logs de diagnóstico
