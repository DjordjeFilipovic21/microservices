# Advantures Service

Servis pokriva domen **Avanture**: kategorije, avanture, termini i recenzije.

## Tehnicke specifikacije

- Framework: Spring Boot 3 (Maven)
- Baza: H2 (file mode)
- Arhitektura: controller -> service -> repository + DTO + mapper
- Validacija: Jakarta Bean Validation
- API dokumentacija: Swagger (springdoc)
- Interna komunikacija: OpenFeign ka `guides-service`
- Otpornost: Resilience4j (`Retry` + `CircuitBreaker` + fallback)

## Port i adrese

- Port: `8085`
- Swagger UI: `http://localhost:8085/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8085/api-docs`
- H2 Console: `http://localhost:8085/h2-console`
- Actuator health: `http://localhost:8085/actuator/health`
- Actuator circuit breakers: `http://localhost:8085/actuator/circuitbreakers`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/advanturesdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Poslovna logika

- Prilikom rezervacije mesta u terminu proverava se kapacitet (`maxParticipants` vs `bookedParticipants`).
- Seed podaci se upisuju samo ako vec ne postoje (`import.sql` je idempotentan).
- Svaki poziv ka `guides-service` ide kroz Feign facade i zasticen je sa 3 retry pokusaja, circuit breaker pravilima i fallback odgovorom.
- U degradiranom rezimu (fallback) sistem vraca smislen DTO odgovor umesto 500 greske.

## Design Pattern-i (Zadatak 2)

- Group A: **Factory Method** (`GuidesClientResultFactory`) za kreiranje standardizovanih SUCCESS/FALLBACK rezultata.
- Group C: **Facade** (`GuidesClientFacade`) koji enkapsulira Feign + Resilience4j pozive.

## Endpointi

- `POST /api/v1/adventures/categories` - kreiranje kategorije
- `GET /api/v1/adventures/categories` - lista kategorija
- `POST /api/v1/adventures` - kreiranje avanture
- `GET /api/v1/adventures/{id}` - detalj avanture
- `GET /api/v1/adventures?difficulty=&categoryId=&maxPrice=` - filtriranje
- `PUT /api/v1/adventures/{id}` - izmena avanture
- `DELETE /api/v1/adventures/{id}` - brisanje avanture
- `GET /api/v1/adventures/popular?fromDateTime=&toDateTime=&minAverageRating=` - slozen upit (join + agregacija)
- `POST /api/v1/adventures/{adventureId}/time-slots` - dodavanje termina
- `POST /api/v1/adventures/time-slots/{slotId}/reserve` - rezervacija mesta
- `POST /api/v1/adventures/{adventureId}/reviews` - dodavanje recenzije
- `GET /api/v1/adventures/{adventureId}/guide-eligibility/{guideId}?onDate=` - Feign validacija vodica (jezici, rejting, sertifikati)
- `GET /api/v1/integration/monitoring/circuit-breaker` - stanje osiguraca za `guidesService`
- `GET /api/v1/integration/monitoring/circuit-breakers` - detaljno stanje svih osiguraca

## Lokalno pokretanje

```powershell
cd C:\Users\vojav\IdeaProjects\ps-project-2025-26-vprljevic_djfilipovic_ostepanovic\advantures-service
mvn spring-boot:run
```

## Testiranje

```powershell
cd C:\Users\vojav\IdeaProjects\ps-project-2025-26-vprljevic_djfilipovic_ostepanovic\advantures-service
mvn test
```

Pri startu se automatski ucitavaju `schema.sql` i `import.sql`.
