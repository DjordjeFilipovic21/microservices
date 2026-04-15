# Advantures Service

Servis pokriva domen **Avanture**: kategorije, avanture, termini i recenzije.

## Tehnicke specifikacije

- Framework: Spring Boot 3 (Maven)
- Baza: H2 (file mode)
- Arhitektura: controller -> service -> repository + DTO + mapper
- Validacija: Jakarta Bean Validation
- API dokumentacija: Swagger (springdoc)

## Port i adrese

- Port: `8085`
- Swagger UI: `http://localhost:8085/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8085/api-docs`
- H2 Console: `http://localhost:8085/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/advanturesdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Poslovna logika

- Prilikom rezervacije mesta u terminu proverava se kapacitet (`maxParticipants` vs `bookedParticipants`).
- Seed podaci se upisuju samo ako vec ne postoje (`import.sql` je idempotentan).

## Endpointi

- `POST /api/v1/adventures/categories` - kreiranje kategorije
- `GET /api/v1/adventures/categories` - lista kategorija
- `POST /api/v1/adventures` - kreiranje avanture
- `GET /api/v1/adventures/{id}` - detalj avanture
- `GET /api/v1/adventures?difficulty=&categoryId=&maxPrice=` - filtriranje
- `PUT /api/v1/adventures/{id}` - izmena avanture
- `DELETE /api/v1/adventures/{id}` - brisanje avanture
- `POST /api/v1/adventures/{adventureId}/time-slots` - dodavanje termina
- `POST /api/v1/adventures/time-slots/{slotId}/reserve` - rezervacija mesta
- `POST /api/v1/adventures/{adventureId}/reviews` - dodavanje recenzije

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
