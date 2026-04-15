## Projekat iz programiranja sistema

Repozitorijum trenutno sadrzi sledece mikroservise:

- `auth-service`
- `gateway-service`
- `booking-service`
- `finance-service`
- `accommodation-service`
- `maintenance-service`
- `advantures-service`
- `guides-service`

Svi servisi su Spring Boot aplikacije sa odvojenim H2 bazama i Swagger/OpenAPI dokumentacijom.

### Portovi

- auth-service: `8079`
- gateway-service: `8080`
- booking-service: `8081`
- finance-service: `8082`
- accommodation-service: `8083`
- maintenance-service: `8084`
- advantures-service: `8085`
- guides-service: `8086`

*drugi mikroservisi bi trebalo da koriste različite portove*

### Vodič za dodavanje novih mikroservisa - Djordje Filipovic

1. Napraviti novi Maven/Spring Boot modul u root folderu repozitorijuma.
2. Dodati naziv novog foldera u root `pom.xml` unutar `modules`.
3. Svaki mikroservis treba da ima sopstveni:
   - `application.properties`
   - `schema.sql`
   - `import.sql`
   - `README.md`
   - odvojenu bazu
4. Svaki servis treba da koristi sopstveni port i sopstvenu H2/PostgreSQL bazu (ili neku drugu po zelji).

### Arhitekturna pravila

- Ako su entiteti u istom mikroservisu, mogu da koriste normalne JPA relacije i strane kljuceve.
- Ako su entiteti u razlicitim mikroservisima, ne koriste se JPA veze izmedju njih, vec samo identifikatori kao sto su `bookingId`, `invoiceId`, `unitId`.
- Svaki mikroservis treba da ostane samostalan na nivou baze i domena.
