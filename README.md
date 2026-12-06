# UberBackendChief

UberBackendChief is a Java 17 and Spring Boot backend for a simplified ride-hailing platform.

## Implemented features

- Responsive single-page app served by Spring Boot at `/`
- Rider registration and login with JWT authentication
- BCrypt password hashing
- Driver profile and vehicle application after rider signup
- Driver approval and rejection
- Driver availability and location updates
- Nearest approved available-driver matching
- Ride request, acceptance, start, completion and cancellation
- Rider and driver ride history
- Wallet top-up and ride payment
- Payment refund with ownership checks
- Ride ratings and average driver rating
- Admin APIs
- MySQL, Flyway and Docker Compose
- Swagger/OpenAPI and actuator health

The browser app uses same-origin API requests and reflects the backend workflows:
signup creates a rider account, riders can apply to drive, assigned drivers can manage
rides, and riders can top up a wallet and pay or refund completed rides. Driver approval
is an administrative action; pending drivers cannot go online. Ride matching assigns a
specific available driver at booking time, so the UI shows that driver's assigned
requests rather than querying a separate public ride marketplace.

Ride booking currently uses manually entered addresses and coordinates; it does not
include map geocoding or device GPS. Payments are internal wallet debits/refunds rather
than an external payment-gateway integration. Driver approval and platform administration
are available through secured APIs, not a separate admin dashboard.

## Architecture

```text
Client -> JWT Security -> Controller -> Service -> Repository -> MySQL
                                      |
                         Haversine distance matching
```

## Core lifecycle

```text
RIDER requests ride
  -> nearest approved driver is assigned
  -> driver accepts
  -> driver starts
  -> driver completes
  -> rider pays
  -> rider submits rating
```

## Requirements

- Java 17
- Maven
- MySQL 8
- Docker with Docker Compose (optional)

## Configuration

Copy `.env.example` and set:

- `DB_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MS`

The database password and JWT secret have no committed production default.

## Run locally

```bash
mvnw.cmd spring-boot:run
```

For a local PowerShell run, configure the required secrets first:

```powershell
$env:DB_PASSWORD = "your-local-mysql-password"
$env:JWT_SECRET = "your-long-random-secret-at-least-256-bits"
.\mvnw.cmd spring-boot:run
```

The bundled frontend is available at `http://localhost:8080/`.
Swagger: `http://localhost:8080/swagger-ui.html`

Health: `http://localhost:8080/actuator/health`

## Run with Docker Compose

```bash
DB_PASSWORD=choose-a-database-password JWT_SECRET=choose-a-long-random-secret docker compose up --build
```

MySQL is internal to the Compose network and is not published to the host.
Set `APP_ADMIN_USERNAME`, `APP_ADMIN_PASSWORD` and `APP_ADMIN_FULL_NAME` to create an initial admin account.

## Testing

```bash
mvnw.cmd clean verify
```

The suite includes application startup and focused ride cancellation and payment refund ownership tests.

## API areas

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/auth/signup` | Create a rider account |
| POST | `/api/v1/auth/login` | Sign in and receive a JWT |
| POST | `/api/v1/drivers/register` | Submit driver license and vehicle details |
| POST | `/api/v1/drivers/me` | Read the authenticated driver's profile |
| POST | `/api/v1/drivers/location?latitude={lat}&longitude={lon}` | Update driver location |
| POST | `/api/v1/drivers/availability?isAvailable={true\|false}` | Set driver availability |
| PUT | `/api/v1/drivers/approve/{id}` | Approve a driver profile (admin) |
| PUT | `/api/v1/drivers/reject/{id}` | Reject a driver profile (admin) |
| POST | `/api/v1/rides/book` | Request a ride and assign a nearby driver |
| PUT | `/api/v1/rides/accept/{rideId}` | Accept an assigned ride |
| PUT | `/api/v1/rides/start/{rideId}` | Start an accepted ride |
| PUT | `/api/v1/rides/complete/{rideId}` | Complete a started ride |
| PUT | `/api/v1/rides/cancel/{rideId}` | Cancel an eligible ride |
| GET | `/api/v1/rides/history/rider` | Read rider ride history |
| GET | `/api/v1/rides/history/driver` | Read assigned driver ride history |
| GET | `/api/v1/payments/balance` | Read wallet balance |
| POST | `/api/v1/payments/topup?amount={amount}` | Add wallet funds |
| POST | `/api/v1/payments/pay/{rideId}` | Pay for a completed ride from wallet |
| POST | `/api/v1/payments/refund/{rideId}` | Refund a ride payment to the rider wallet |
| GET | `/api/v1/payments/history` | Read payment history |
| POST | `/api/v1/ratings/submit` | Submit a rating for a completed ride |
| GET | `/api/v1/ratings/driver/{driverUserId}` | Read a driver's average rating |
| GET | `/api/v1/admin/stats` | Read platform statistics (admin) |
| GET | `/api/v1/admin/drivers` | List drivers (admin) |

Ride booking accepts `pickupLatitude`, `pickupLongitude`, `pickupAddress`,
`dropLatitude`, `dropLongitude`, and `dropoffAddress` in its JSON request body.
Older clients may still send the original misspelled address keys.
