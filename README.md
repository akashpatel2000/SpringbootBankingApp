# Spring Boot Banking API

This is a demo project for a banking system built with Spring Boot. It provides a REST API for managing bank accounts and includes a basic web interface.

## Features
- Create, read, update, and delete bank accounts.
- Deposit and withdraw funds from accounts.
- Automatic data seeding of three sample accounts on startup.
- No authentication or login system is implemented; this is a demo application.

## Prerequisites
- Java 17 or higher.

## How to Run

### Windows
To run the application:
```cmd
mvnw.cmd spring-boot:run
```
To run the tests:
```cmd
mvnw.cmd test
```

### Mac / Linux
To run the application:
```bash
./mvnw spring-boot:run
```
To run the tests:
```bash
./mvnw test
```

After starting, the application is accessible at:
http://localhost:8080

## API Endpoints

| Method | Path | JSON Body |
|---|---|---|
| GET | `/api/accounts` | None |
| GET | `/api/accounts/{id}` | None |
| POST | `/api/accounts/createAccount` | `{"accountNumber": 1001, "balance": 5000, "accountHolderName": "Name"}` |
| PUT | `/api/accounts/deposit/{id}` | None (Query param: `amount`) |
| PUT | `/api/accounts/withdraw/{id}` | None (Query param: `amount`) |
| PUT | `/api/accounts/delete/{id}` | None |

## Screenshots
![Application Screenshot](docs/screenshot.png)

## File Overview
- `src/main/java/com/example/demo/entity/`: Contains the `Account` and `Person` data models.
- `src/main/java/com/example/demo/repository/`: Contains the `BankRepository` for database operations.
- `src/main/java/com/example/demo/service/`: Contains the `BankService` for business logic.
- `src/main/java/com/example/demo/controller/`: Contains the `BankController` for REST endpoints.
- `src/main/java/com/example/demo/DataSeeder.java`: Handles initial data population.
- `src/main/resources/static/index.html`: Basic web interface.
