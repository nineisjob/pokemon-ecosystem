# Pokémon Ecosystem - Microservicios

Ecosistema de microservicios para descubrir Pokémon, capturarlos en una colección personal y simular batallas.

## 🏗️ Arquitectura

### Servicios

1. **Discovery Service** (Puerto 8080)
   - Proxy inteligente hacia PokeAPI con caché Redis
   - TTL: 24 horas
   - Filtro de datos: id, name, base_experience, types, stats

2. **Collection Service** (Puerto 8081)
   - CRUD de entrenadores y sus equipos
   - Límite: 6 Pokémon por entrenador
   - PostgreSQL para persistencia

3. **Battle Engine** (Puerto 8082)
   - Lógica de combate y cálculo de daño
   - Pattern Strategy para efectividad de tipos
   - Batallas efímeras (sin persistencia)

## 🚀 Inicio Rápido

### Prerrequisitos
- Docker y Docker Compose
- Java 17 (para desarrollo local)
- Maven 3.9+

### Con Docker Compose

```bash
docker-compose up --build
```

### Desarrollo Local

1. Iniciar dependencias:
```bash
docker-compose up redis postgres
```

2. Compilar y ejecutar cada servicio:
```bash
# Discovery Service
cd discovery-service
mvn spring-boot:run

# Collection Service
cd collection-service
mvn spring-boot:run

# Battle Engine
cd battle-engine
mvn spring-boot:run
```

## 📖 API Endpoints

### Discovery Service

```http
GET /api/v1/pokemon/{name}
GET /api/v1/pokemon/id/{id}
```

### Collection Service

```http
POST   /api/v1/trainers                    # Crear entrenador
GET    /api/v1/trainers/{name}             # Obtener entrenador
GET    /api/v1/trainers/id/{id}            # Obtener entrenador por ID
POST   /api/v1/trainers/{trainerId}/pokemon  # Capturar Pokémon
DELETE /api/v1/trainers/{trainerId}/pokemon/{pokemonId}  # Liberar Pokémon
```

### Battle Engine

```http
POST /api/v1/battle/simulate
```

## 🧪 Ejemplos de Uso

### 1. Crear Entrenador

```bash
curl -X POST http://localhost:8081/api/v1/trainers \
  -H "Content-Type: application/json" \
  -d '{"name": "Ash", "email": "ash@pokemon.com"}'
```

### 2. Obtener Pokémon de PokeAPI

```bash
curl http://localhost:8080/api/v1/pokemon/pikachu
```

### 3. Capturar Pokémon

```bash
curl -X POST http://localhost:8081/api/v1/trainers/{trainerId}/pokemon \
  -H "Content-Type: application/json" \
  -d '{
    "pokemonId": 25,
    "pokemonName": "Pikachu",
    "baseExperience": 112,
    "types": ["electric"],
    "stats": {"hp": 35, "attack": 55, "defense": 40, "specialAttack": 50, "specialDefense": 50, "speed": 90}
  }'
```

### 4. Simular Batalla

```bash
curl -X POST http://localhost:8082/api/v1/battle/simulate \
  -H "Content-Type: application/json" \
  -d '[
    {
      "pokemonId": 25,
      "pokemonName": "Pikachu",
      "types": ["electric"],
      "stats": {"attack": 55, "defense": 40, "speed": 90}
    },
    {
      "pokemonId": 4,
      "pokemonName": "Charmander",
      "types": ["fire"],
      "stats": {"attack": 52, "defense": 43, "speed": 65}
    }
  ]'
```

## 📊 Diagrama de Arquitectura

```
┌─────────────┐      ┌──────────────────┐
│   Cliente   │─────>│  Discovery       │
└─────────────┘      │  Service (8080)  │
                     │  + Redis Cache   │
                     └────────┬─────────┘
                              │
                     ┌────────▼─────────┐
                     │   PokeAPI        │
                     │   (Externa)      │
                     └──────────────────┘

┌─────────────┐      ┌──────────────────┐
│   Cliente   │─────>│  Collection      │
└─────────────┘      │  Service (8081)  │
                     │  + PostgreSQL    │
                     └──────────────────┘

┌─────────────┐      ┌──────────────────┐
│   Cliente   │─────>│  Battle Engine   │
└─────────────┘      │  (8082)          │
                     │  + Strategy Pattern│
                     └──────────────────┘
```

## 🛠️ Tecnologías

- Java 17
- Spring Boot 3.2
- Redis (Caché)
- PostgreSQL (Persistencia)
- Maven (Build)
- Docker & Docker Compose
- Resilience4j (Circuit Breaker & Retry)

## 📝 Reglas de Negocio

### Discovery
- Caché de 24 horas en Redis
- Datos inmutables de PokeAPI
- Filtro de datos (solo campos esenciales)

### Collection
- Máximo 6 Pokémon por entrenador
- Validación de existencia vía Discovery Service
- Entrenador debe estar registrado antes de capturar

### Battle
- Fórmula: `(Attack × Multiplier) - Defense`
- Multiplicadores por tipo: Ventaja (2.0x), Desventaja (0.5x), Neutro (1.0x)
- Batallas efímeras (sin persistencia)
