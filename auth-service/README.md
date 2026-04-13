# Auth Service

Auth Service je centralni izvor identiteta za projekat. Cuva korisnike, njihove uloge i hashirane API kljuceve.

## Lokalno pokretanje

Servis se pokrece na portu `8079`.

```bash
mvn spring-boot:run
```

Korisni URL-ovi:

- Swagger UI: `http://localhost:8079/swagger-ui.html`
- Actuator health: `http://localhost:8079/actuator/health`
- H2 console: `http://localhost:8079/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/authdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- Username: `sa`
- Password: prazno

## Demo API kljucevi

API kljucevi se u bazi cuvaju kao SHA-256 hash. Ove plain vrednosti postoje samo za lokalno testiranje:
- admin-api-key
- guest-api-key
- guide-api-key
- inactive-api-key

## Validacija identiteta

Gateway ce pozivati:

```http
GET /api/v1/auth/validate
X-API-KEY: admin-api-key
```

Primer uspesnog odgovora:

```json
{
  "valid": true,
  "userId": 1,
  "username": "admin",
  "roles": ["ADMIN", "GUEST"]
}
```

Ako header nedostaje, API key nije poznat ili korisnik nije aktivan, servis vraca `401 Unauthorized`.
