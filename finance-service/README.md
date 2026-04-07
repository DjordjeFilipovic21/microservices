# Finance Service

Finance servis pokriva fakture, poreske stope, metode placanja i transakcije.

## Pokretanje

```powershell
.\mvnw.cmd spring-boot:run
```

Servis radi na portu `8082`.

## Swagger i H2

- Swagger UI: `http://localhost:8082/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8082/api-docs`
- H2 Console: `http://localhost:8082/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/financedb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Glavni endpointi

- `POST /api/v1/tax-rates`
- `GET /api/v1/tax-rates`
- `GET /api/v1/tax-rates/{id}`
- `POST /api/v1/payment-methods`
- `GET /api/v1/payment-methods`
- `GET /api/v1/payment-methods/{id}`
- `POST /api/v1/invoices`
- `GET /api/v1/invoices/{id}`
- `GET /api/v1/invoices/{id}/total`
- `POST /api/v1/invoices/{id}/transactions`
- `GET /api/v1/system/status`

## Model

Glavni entiteti:

- `TaxRate`
- `PaymentMethod`
- `Invoice`
- `Transaction`

Finance servis koristi sopstvenu bazu. Veza prema booking domenu modelovana je samo preko `bookingId`, bez JPA relacije ka booking servisu.

## Poslovna logika

- ukupni iznos fakture racuna se na osnovu `subtotal` i procenata iz `TaxRate`
- transakcija ne moze da preplati fakturu
- neaktivan payment method ne moze da se koristi
- puna uplata automatski prebacuje invoice u status `PAID`

## Seed podaci

Pri startu se izvrsavaju:

- `schema.sql`
- `import.sql`

Seed podaci ubacuju poreske stope, payment method, jednu fakturu i jednu transakciju.
