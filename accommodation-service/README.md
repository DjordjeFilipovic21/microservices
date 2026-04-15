# Accommodation Service

Accommodation servis pokriva domen smeštajnih jedinica, sadržaja, sezonskih cena i kalendara dostupnosti.

## Pokretanje

```powershell
.\mvnw.cmd spring-boot:run
```

Servis radi na portu `8083`.

## Swagger i H2

- Swagger UI: `http://localhost:8083/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8083/api-docs`
- H2 Console: `http://localhost:8083/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/accommodationdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Poslovna logika

- `Unit` predstavlja smeštajnu jedinicu sa tipom, osnovnom cenom i adresom.
- `Facility` predstavlja sadržaj koji može biti povezan sa više jedinica i opciono dodaje fiksnu doplatu.
- `PriceTier` definiše sezonski multiplikator cene za jedinicu.
- `AvailabilityCalendar` prati blokirane intervale i sprečava preklapanje termina.
- `price-preview` endpoint računa ukupnu cenu na osnovu broja noćenja, sezonskih multiplikatora i doplata sadržaja.

## Zadatak 2

- Servis izlaže DTO endpoint-e koje koristi `maintenance-service` preko OpenFeign klijenta.
- Najvažniji remote endpoint-i su:
  - `GET /api/v1/units/{id}`
  - `GET /api/v1/units/{id}/price-preview`
  - `GET /api/v1/units/{id}/availability-status`
- Implementiran je dodatni složeni upit:
  - `GET /api/v1/units/facility-summary`
- Ovaj servis učestvuje u internoj komunikaciji isključivo preko DTO objekata.

## Globalna integracija

- `accommodation-service` sada koristi OpenFeign prema `booking-service`.
- Zaglavlja `X-Request-Id`, `X-Authenticated-User` i `X-User-Role` automatski se prosleđuju dalje ka `booking-service`.
- Pri proveri dostupnosti jedinice kombinuju se:
  - lokalni `AvailabilityCalendar`
  - zauzetost iz `booking-service`
- Brisanje jedinice je blokirano ako `booking-service` prijavi aktivne rezervacije.

## Glavni endpointi

- `POST /api/v1/units`
- `GET /api/v1/units/{id}`
- `PUT /api/v1/units/{id}`
- `DELETE /api/v1/units/{id}`
- `GET /api/v1/units/search`
- `GET /api/v1/units/{id}/price-preview`
- `GET /api/v1/units/{id}/availability-status`
- `GET /api/v1/units/facility-summary`
- `POST /api/v1/facilities`
- `GET /api/v1/facilities`
- `POST /api/v1/price-tiers`
- `POST /api/v1/availability-blocks`

## Seed podaci

Pri startu se izvršavaju:

- `schema.sql`
- `import.sql`
