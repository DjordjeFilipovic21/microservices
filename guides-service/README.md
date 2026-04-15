# Guides Service

Servis pokriva domen **Vodici**: profili vodica, jezici, veze vodic-jezik i sertifikati.

## Tehnicke specifikacije

- Framework: Spring Boot 3 (Maven)
- Baza: H2 (file mode)
- Arhitektura: controller -> service -> repository + DTO + mapper
- Validacija: Jakarta Bean Validation
- API dokumentacija: Swagger (springdoc)
- Monitoring: Spring Boot Actuator

## Port i adrese

- Port: `8086`
- Swagger UI: `http://localhost:8086/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8086/api-docs`
- H2 Console: `http://localhost:8086/h2-console`
- Actuator health: `http://localhost:8086/actuator/health`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/guidesdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Poslovna logika

- Sertifikat ne moze biti kreiran sa isteklim datumom (`expirationDate` mora biti u buducnosti).
- Seed podaci se upisuju samo ako vec ne postoje (`import.sql` je idempotentan).
- Endpoint `GET /api/v1/guides/certified` koristi slozen upit (JOIN + filter + sortiranje) za pronalazak sertifikovanih vodica.

## Endpointi

- `POST /api/v1/guides` - kreiranje vodica
- `GET /api/v1/guides/{id}` - detalj vodica
- `GET /api/v1/guides?language=&minRating=` - filtriranje vodica
- `GET /api/v1/guides/certified?language=&minRating=&onDate=` - slozen filter sertifikovanih vodica
- `PUT /api/v1/guides/{id}` - izmena vodica
- `DELETE /api/v1/guides/{id}` - brisanje vodica
- `POST /api/v1/guides/languages` - kreiranje jezika
- `GET /api/v1/guides/languages` - lista jezika
- `POST /api/v1/guides/{guideId}/languages` - dodela jezika vodicu
- `GET /api/v1/guides/{guideId}/languages` - jezici dodeljeni vodicu
- `POST /api/v1/guides/{guideId}/certifications` - dodavanje sertifikata
- `GET /api/v1/guides/{guideId}/certifications/active?onDate=` - aktivni sertifikati

## Lokalno pokretanje

```powershell
cd C:\Users\vojav\IdeaProjects\ps-project-2025-26-vprljevic_djfilipovic_ostepanovic\guides-service
mvn spring-boot:run
```

## Testiranje

```powershell
cd C:\Users\vojav\IdeaProjects\ps-project-2025-26-vprljevic_djfilipovic_ostepanovic\guides-service
mvn test
```

Pri startu se automatski ucitavaju `schema.sql` i `import.sql`.
