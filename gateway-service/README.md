# Gateway Service

Gateway Service je centralna ulazna tacka sistema. Spoljni klijenti treba da zovu Gateway na portu `8080`, a Gateway zatim validira identitet, proverava pristup ruti i prosledjuje zahtev internim servisima.

| Gateway path | Interni servis |
| --- | --- |
| `/api/v1/bookings/**` | `booking-service` |
| `/api/v1/guests/**` | `booking-service` |
| `/api/v1/cancellation-policies/**` | `booking-service` |
| `/api/v1/invoices/**` | `finance-service` |
| `/api/v1/payment-methods/**` | `finance-service` |
| `/api/v1/tax-rates/**` | `finance-service` |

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
- `GUEST` moze na `GET /api/v1/bookings/**`, `POST /api/v1/bookings/**`, `GET /api/v1/guests/**` i `GET /api/v1/cancellation-policies/**`.
- `GUIDE` moze na `GET /api/v1/bookings/**`, `GET /api/v1/guests/**` i `GET /api/v1/cancellation-policies/**`.
- Finance rute su dozvoljene samo za `ADMIN`.

Kada korisnik nema potrebnu rolu, Gateway vraca `403 Forbidden`.

## Downstream Headeri

Gateway ne prosledjuje `X-API-KEY` internim servisima. Umesto toga dodaje:

- `X-Authenticated-User`
- `X-Authenticated-User-Id`
- `X-User-Roles`

## Response Headeri

Svaki odgovor sada dobija i:

- `X-Gateway-Processing-Time-Ms`
- `X-Eco-Service-Status: GATEWAY_PROCESSED`

## Rate Limiting

Kriticne rute trenutno su:

- `POST /api/v1/bookings/**`
- `POST /api/v1/invoices/**`

Limit je `5` zahteva u `60` sekundi po kombinaciji `clientIp + userId`. Kada je limit prekoracen, Gateway vraca `429 Too Many Requests`.

