# fsadexam

Spring Boot REST API for Invoice management (JPA + H2).

## Running

1. Ensure you have Maven installed (or add a Maven wrapper to this project).
2. From the project root:

```bash
mvn spring-boot:run
```

The application starts on `http://localhost:8080`.

## Endpoints

### Create Invoice (POST)
POST `http://localhost:8080/api/invoices`

Body (JSON):
```json
{
  "invoiceId": "INV-001",
  "name": "Acme Supplies",
  "date": "2026-03-14",
  "status": "PENDING",
  "amount": 199.95
}
```

### List all invoices (GET)
GET `http://localhost:8080/api/invoices`

### Get invoice by ID (GET)
GET `http://localhost:8080/api/invoices/INV-001`

## Database

Uses an in-memory H2 database named `fsadexam`.

You can access the H2 console at:

`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:fsadexam`
- User: `sa`
- Password: (empty)
