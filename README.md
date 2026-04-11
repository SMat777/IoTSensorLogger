# IoT Sensor Logger

En REST API til modtagelse og lagring af sensordata fra IoT-enheder – bygget med Spring Boot.

Hobbyprojekt inspireret af 8 års arbejde med IoT-målere hos Brunata A/S, hvor data fra smarte målere registreres og tilgås via databasekald og mobilplatform.

## Teknologier

- **Java 23 / Spring Boot 3**
- **Spring Data JPA** – databaselag med automatisk query-generering
- **H2** – in-memory database
- **Swagger / OpenAPI** – automatisk API-dokumentation
- **JUnit 5 + Mockito** – 13 tests (service + controller)

## Endpoints

| Metode | Endpoint | Beskrivelse |
|---|---|---|
| POST | `/readings` | Send aflæsning fra enhed |
| GET | `/readings` | Hent alle aflæsninger |
| GET | `/readings/{deviceId}` | Historik for én enhed (nyeste først) |
| GET | `/readings/{deviceId}/latest` | Seneste aflæsning for én enhed |

## Kør projektet

Kræver Java 17+ og Maven.

```bash
mvn spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger`

## Eksempel – send aflæsning

```json
POST /readings
{
  "deviceId": "meter-042",
  "value": 21.4,
  "unit": "°C",
  "timestamp": "2026-04-10T12:00:00"
}
```

Hvis `timestamp` udelades sættes den automatisk til modtagelsestidspunktet.

## Tests

```bash
mvn test
```

13 tests fordelt på service-lag (unit tests med Mockito) og controller-lag (MockMvc).
