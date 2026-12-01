# Hospital Management System

A backend project for managing patient records, with a planned Spring Boot REST API, MySQL persistence, and JWT-based authentication.

## User guide

### Requirements

- Java 21
- MySQL Server
- Git
- A REST client such as `curl`, Postman, or Insomnia

### Clone the repository

```bash
git clone https://github.com/BarathKamal/hospital_management_system.git
cd hospital_management_system
```

To work from the project integration branch, check it out with `git switch main`.

### Database setup

Create the database in MySQL:

```sql
CREATE DATABASE hospital_management_system;
```

When the Spring Boot application configuration is available, set its datasource URL to `jdbc:mysql://localhost:3306/hospital_management_system` and provide your local MySQL username and password. Keep credentials private; do not commit real passwords.

### Server address and port

The intended server port is **8082**. When the Spring Boot application is present and running, its base URL will be:

```text
http://localhost:8082
```

Configure Spring Boot with `server.port=8082` in `src/main/resources/application.properties` (or set the equivalent environment-specific configuration).

### REST API route plan

The routes below describe the API planned by the project workflow. They are not currently exposed by the `main` branch: this branch does not contain the Spring application, controller classes, or build descriptor. The API becomes callable after those pieces are added and the server is started.

| Method | Path | Purpose | Request body |
| --- | --- | --- | --- |
| `POST` | `/api/auth/register` | Register a user | JSON with email and password |
| `POST` | `/api/auth/login` | Authenticate and obtain a JWT | JSON with email and password |
| `POST` | `/api/patients` | Create a patient record | Patient JSON |
| `GET` | `/api/patients` | List patient records | — |
| `GET` | `/api/patients/{id}` | Get a patient by ID | — |
| `PUT` | `/api/patients/{id}` | Update a patient record | Patient JSON |
| `DELETE` | `/api/patients/{id}` | Delete a patient record | — |

For example, once the corresponding controller is implemented and the server is running, a REST client would send a request to `http://localhost:8082/api/patients`. Protected patient routes are intended to use the JWT returned by login in an `Authorization: Bearer <token>` header.

## Project description and workflow

The Hospital Management System is intended to securely manage patient information. Its planned design uses Spring Boot for the REST service, Spring Security and JWT for authentication and authorization, and MySQL for persistent storage.

The project workflow is organized into these use cases:

1. **Create the project:** Set up the Spring Boot application and database connectivity.
2. **Create entity classes:** Model users, roles, and patients.
3. **Create the repository layer:** Use Spring Data repositories for user and patient data access.
4. **Create DTO classes:** Define authentication request/response and patient data transfer objects.
5. **Create the service layer:** Implement registration, password encoding, login, token generation, and patient CRUD business logic.
6. **Create JWT classes:** Add token generation and validation, an authentication filter, and security configuration.
7. **Create the controller layer:** Expose registration, login, and patient CRUD REST routes and connect requests to the service layer.

## Current `main` branch contents

The `main` branch currently contains this guide and `.gitignore`. The Spring Boot sources, controllers, runtime configuration, and Maven build descriptor are not present on this branch, so the setup and route information above is a guide to the intended application rather than a claim that the API can currently be launched from `main`.
