# Booking Service

Booking servis pokriva domen rezervacija i gostiju.

## Pokretanje

```powershell
.\mvnw.cmd spring-boot:run
```

Servis radi na portu `8081`.

## Swagger i H2

- Swagger UI: `http://localhost:8081/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8081/api-docs`
- H2 Console: `http://localhost:8081/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/bookingdb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Glavni endpointi

- `POST /api/v1/guests`
- `GET /api/v1/guests`
- `GET /api/v1/guests/{id}`
- `POST /api/v1/bookings`
- `GET /api/v1/bookings/{id}`
- `PUT /api/v1/bookings/{id}/status`
- `GET /api/v1/bookings/{id}/price-preview`
- `POST /api/v1/cancellation-policies`
- `GET /api/v1/cancellation-policies`
- `GET /api/v1/cancellation-policies/{id}`
- `GET /api/v1/system/status`

## Model

Glavni entiteti:

- `Guest`
- `Booking`
- `CancellationPolicy`
- `AddOnItem`
- `BookingStatusLog`

Booking servis koristi sopstvenu bazu. Relacije unutar servisa modelovane su kao JPA veze i strani kljucevi.

## Seed podaci

Pri startu se izvrsavaju:

- `schema.sql`
- `import.sql`

Seed podaci ubacuju po jednog gosta, cancellation policy, booking, add-on item i booking status log.
