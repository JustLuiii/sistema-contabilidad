# Accounting System

A web-based general ledger built with **Java 21 and Spring Boot 3**. It manages the chart of accounts, currencies and subsidiary systems, and records journal entries — entered by hand or posted automatically by other systems through a REST web service.

![Dashboard](docs/screenshots/01-dashboard.png)

## Features

- **Dashboard** with live counts of active accounts, currencies, subsidiary systems and journal entries.
- **Chart of accounts** with account type, currency, level (1–3), parent account, balance and whether the account accepts postings.
- **Account types** (Assets, Liabilities, Equity, Revenue, Expenses) with their normal balance: debit or credit.
- **Currencies** with exchange rates that update in one click from a public exchange-rate API.
- **Subsidiary systems** (Billing, Payroll, AR, AP…) that post entries to the ledger.
- **Journal entries** — create, edit and delete them, with amounts formatted and statuses at a glance.
- **Advanced search** of entries by account, subsidiary system, date range and status.
- **REST API** so subsidiary systems can post balanced journal entries automatically.

## Screenshots

| Chart of accounts | New ledger account |
|---|---|
| ![Chart of accounts](docs/screenshots/02-chart-of-accounts.png) | ![New ledger account form](docs/screenshots/03-new-account-form.png) |

| Journal entries | Advanced search |
|---|---|
| ![Journal entries](docs/screenshots/04-journal-entries.png) | ![Advanced search](docs/screenshots/05-advanced-search.png) |

| Currencies | Account types |
|---|---|
| ![Currencies](docs/screenshots/06-currencies.png) | ![Account types](docs/screenshots/07-account-types.png) |

| Subsidiary systems |
|---|
| ![Subsidiary systems](docs/screenshots/08-subsidiary-systems.png) |

## Tech stack

| Layer | Technology |
|---|---|
| Backend | Java 21, Spring Boot 3.5 (Web, Data JPA, Validation), Lombok |
| Views | Thymeleaf, Bootstrap 5, Bootstrap Icons, custom CSS |
| Database | H2 (file-based, stored in `database/`) |
| Build & deploy | Maven Wrapper, Docker (multi-stage build) |

## Getting started

**Requirements:** Java 21 or newer. Maven is not needed — the project ships with the Maven Wrapper.

```bash
git clone https://github.com/JustLuiii/sistema-contabilidad.git
cd sistema-contabilidad

# Windows
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

Then open <http://localhost:8080>.

The port can be changed with the `PORT` environment variable. The H2 console is available at `/h2-console` (JDBC URL `jdbc:h2:file:./database/contabilidad`, user `sa`, no password).

### Run with Docker

```bash
docker build -t accounting-system .
docker run -p 8080:8080 accounting-system
```

## Web services

### 1. Exchange-rate sync (consumes a public API)

`POST /monedas/actualizar-tasas` — triggered by the **Update rates** button on the Currencies screen. It calls `https://open.er-api.com/v6/latest/USD` and updates each currency's latest exchange rate against the Dominican Peso (DOP).

### 2. Automatic journal entry posting (for subsidiary systems)

`POST /api/entradas`

The subsidiary system sends one line with the account to debit, the account to credit and the amount. The ledger assigns the entry number, the date and the status itself, so the client must not send them.

```json
{
  "auxiliarId": 2,
  "cuentaDebitoId": 3,
  "cuentaCreditoId": 1,
  "descripcion": "Payroll, first half of August",
  "monto": 50000.00
}
```

Response — `201 Created`:

```json
{
  "numeroAsiento": 7,
  "fecha": "2026-08-06",
  "descripcion": "Payroll, first half of August",
  "auxiliar": "Payroll",
  "cuentaDebito": "Petty Cash",
  "cuentaCredito": "Cash on Hand",
  "monto": 50000.00,
  "estado": "ACTIVO",
  "mensaje": "Journal entry recorded successfully"
}
```

The API answers `400 Bad Request`, with the details in `errores`, when the subsidiary system or an account does not exist or is inactive, when an account does not accept postings, or when the debit and credit accounts are the same.

### 3. Lookup endpoints

| Method | Endpoint | Returns |
|---|---|---|
| `GET` | `/api/entradas?auxiliarId=` | Recorded journal entry lines, optionally filtered by subsidiary system |
| `GET` | `/api/cuentas` | Chart of accounts |
| `GET` | `/api/auxiliares` | Subsidiary systems |
| `GET` | `/entradas/buscar?cuentaId=&auxiliarId=&fechaDesde=&fechaHasta=&estado=` | Advanced search screen (all parameters optional) |

CORS is enabled so other teams' systems can call the API from the browser.

> API field names are in Spanish (`cuentaDebitoId`, `monto`…) because they are the contract agreed with the other teams' subsidiary systems.

## Project structure

```
src/main/java/com/contabilidad/sistemacontabilidad/
├── config/        CORS and HTTP client configuration
├── controller/    Web screens and REST API controllers
├── dto/           API request and response objects
├── entity/        JPA entities (accounts, currencies, entries…)
├── repository/    Spring Data repositories
└── service/       Business rules and validations
src/main/resources/
├── templates/     Thymeleaf views (shared layout in fragments/layout.html)
├── static/css/    Stylesheet
└── data.sql       Seed data
```

## Authors

Course project at Universidad APEC by **Bryan Sanchez** and **Luis Acevedo**.
