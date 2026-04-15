# Maintenance Service

Maintenance servis pokriva domen zaposlenih, zadataka održavanja, radnih naloga i istorije intervencija po smeštajnoj jedinici.

## Pokretanje

```powershell
.\mvnw.cmd spring-boot:run
```

Servis radi na portu `8084`.

## Swagger i H2

- Swagger UI: `http://localhost:8084/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8084/api-docs`
- H2 Console: `http://localhost:8084/h2-console`

H2 konekcija:

- JDBC URL: `jdbc:h2:file:./data/maintenancedb;MODE=PostgreSQL;AUTO_SERVER=TRUE`
- korisnik: `sa`
- lozinka: prazno

## Poslovna logika

- `Worker` čuva zaposlene i njihovu specijalnost.
- `MaintenanceTask` čuva katalog tipova poslova i procenjeno trajanje.
- `WorkOrder` povezuje `unitId`, radnika i zadatak, uz status naloga.
- `MaintenanceLog` beleži završene intervencije za konkretnu jedinicu.
- Završavanje naloga automatski popunjava `completionDate` i upisuje log.

## Zadatak 2

- `maintenance-service` koristi OpenFeign klijent prema `accommodation-service`.
- Implementirane Feign metode:
  - `GET /api/v1/units/{id}`
  - `GET /api/v1/units/{id}/price-preview`
  - `GET /api/v1/units/{id}/availability-status`
- Svaki Feign poziv je zaštićen sa:
  - `CircuitBreaker`
  - `Retry` sa 3 pokušaja za read operacije
  - fallback metodom koja vraća kontrolisani DTO odgovor
- Implementirani obrasci:
  - `Facade`: `AccommodationClientFacade`
  - `Factory Method`: `AccommodationClientResultFactory`
  - `Strategy`: `WorkOrderStatusStrategy` implementacije za obradu promena statusa
- Monitoring stanja osigurača:
  - `GET /api/v1/integration/circuit-breaker`
  - `GET /actuator/circuitbreakers`
  - `GET /actuator/circuitbreakerevents`
  - `GET /actuator/retries`
- Dodatne validacije:
  - provera postojanja remote jedinice
  - provera da jedinica nije blokirana za zadati datum
  - provera da radnik ima odgovarajuću specijalnost za task
  - provera da ne postoji dupli aktivni radni nalog za isti `unitId`, task i datum

## Globalna integracija

- `maintenance-service` prosleđuje `X-Request-Id`, `X-Authenticated-User` i `X-User-Role` kroz Feign pozive ka `accommodation-service`.
- Ako zaglavlja ne stignu sa spoljnog zahteva, servis generiše sistemske identifikacione vrednosti za interni poziv.
- Dolazni zahtevi validiraju konzistentnost identifikacionih zaglavlja pre ulaska u kontrolere.

## Glavni endpointi

- `POST /api/v1/workers`
- `GET /api/v1/workers`
- `POST /api/v1/tasks`
- `GET /api/v1/tasks`
- `POST /api/v1/work-orders`
- `GET /api/v1/work-orders/{id}`
- `GET /api/v1/work-orders/search`
- `GET /api/v1/work-orders/worker-load`
- `GET /api/v1/work-orders/{id}/unit-context`
- `GET /api/v1/work-orders/{id}/unit-price-preview`
- `PUT /api/v1/work-orders/{id}/status`
- `DELETE /api/v1/work-orders/{id}`
- `GET /api/v1/units/{unitId}/maintenance-logs`
- `GET /api/v1/integration/units/{unitId}`
- `GET /api/v1/integration/units/{unitId}/availability-status`
- `GET /api/v1/integration/units/{unitId}/price-preview`
- `GET /api/v1/integration/circuit-breaker`
