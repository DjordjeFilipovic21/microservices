# Gateway Service

Gateway Service je centralna ulazna tacka sistema. Spoljni klijenti zovu Gateway na portu `8080`, a Gateway validira identitet preko Auth Service-a, proverava role, primenjuje rate limiting i prosledjuje zahtev internim servisima.

## Portovi

| Servis | Port |
| --- | --- |
| `gateway-service` | `8080` |
| `auth-service` | `8079` |
| `booking-service` | `8081` |
| `finance-service` | `8082` |
| `accommodation-service` | `8083` |
| `maintenance-service` | `8084` |
| `advantures-service` | `8085` |
| `guides-service` | `8086` |

## Rute

| Gateway path | Interni servis |
| --- | --- |
| `/api/v1/bookings/**` | `booking-service` |
| `/api/v1/guests/**` | `booking-service` |
| `/api/v1/cancellation-policies/**` | `booking-service` |
| `/api/v1/invoices/**` | `finance-service` |
| `/api/v1/payment-methods/**` | `finance-service` |
| `/api/v1/tax-rates/**` | `finance-service` |
| `/api/v1/units/*/maintenance-logs/**` | `maintenance-service` |
| `/api/v1/units/**` | `accommodation-service` |
| `/api/v1/facilities/**` | `accommodation-service` |
| `/api/v1/price-tiers/**` | `accommodation-service` |
| `/api/v1/availability-blocks/**` | `accommodation-service` |
| `/api/v1/work-orders/**` | `maintenance-service` |
| `/api/v1/workers/**` | `maintenance-service` |
| `/api/v1/tasks/**` | `maintenance-service` |
| `/api/v1/integration/**` | `maintenance-service` |
| `/api/v1/adventures/**` | `advantures-service` |
| `/api/v1/guides/**` | `guides-service` |

Ruta za maintenance logs mora biti definisana pre generalne `/api/v1/units/**` rute, jer bi inace zahtev otisao na accommodation servis.

## Public Endpointi

Ove rute ne traze `X-API-KEY`:

- `GET /api/v1/system/status`
- `/actuator/**`
- `/swagger-ui.html`
- `/api-docs/**`

## API Key Validacija

Za poslovne rute Gateway trazi `X-API-KEY` header i poziva Auth Service:

```http
GET http://localhost:8080/api/v1/bookings/1
X-API-KEY: admin-api-key
```


Ako key nedostaje ili nije validan, Gateway vraca `401`. Ako Auth Service nije dostupan, Gateway vraca `503`.

## Role Pravila

- `ADMIN` moze da pristupi svim rutama.
- `GUEST` moze da cita booking/accommodation/adventure/guide rute, kreira booking, rezervise adventure termin i dodaje adventure review.
- `GUIDE` moze da cita booking/accommodation/adventure/guide rute i upravlja adventure/guide domenima.
- Finance rute su dozvoljene samo za `ADMIN`.
- Maintenance rute su dozvoljene samo za `ADMIN`.
- Accommodation write rute su dozvoljene samo za `ADMIN`.

Kada korisnik nema potrebnu rolu, Gateway vraca `403 Forbidden`.

## Downstream Headeri

Gateway ne prosledjuje `X-API-KEY` internim servisima. Umesto toga dodaje:

- `X-Authenticated-User`
- `X-Authenticated-User-Id`
- `X-User-Role`
- `X-Request-Id`

## Response Headeri

Svaki odgovor dobija:

- `X-Gateway-Processing-Time-Ms`
- `X-Eco-Service-Status: GATEWAY_PROCESSED`

## Rate Limiting

Kriticne rute su:

- `POST /api/v1/bookings/**`
- `POST /api/v1/invoices/**`
- `POST /api/v1/adventures/time-slots/*/reserve`
- `POST /api/v1/adventures/*/reviews`
- `POST /api/v1/work-orders/**`

Limit je `5` zahteva u `60` sekundi po kombinaciji `clientIp + userId`. Kada je limit prekoracen, Gateway vraca `429 Too Many Requests`.

