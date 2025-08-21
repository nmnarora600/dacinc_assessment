# Dealer & Vehicle Management API — dacinc Assessment

This project was developed as part of a technical assessment for **dacinc**.  
The assignment evaluates attention to detail, adherence to best practices, and ability to deliver a complete solution.

---

## Assessment Overview

**Task 1: Dealer & Vehicle Management API**  
- Entities:  
  - Dealer: `id`, `name`, `email`, `subscriptionType (BASIC/PREMIUM)`  
  - Vehicle: `id`, `dealerId (FK)`, `model`, `price`, `status (AVAILABLE/SOLD)`  
- Features:  
  - CRUD REST APIs for dealers and vehicles  
  - API to fetch vehicles belonging to **PREMIUM** dealers only  
- Deliverables:  
  - Spring Boot project with working APIs  
  - SQL schema (via JPA auto-generation or manual script)  
  - Postman collection or Swagger for testing  

**Task 2: Payment Gateway Simulation**  
- Endpoint: `/api/payment/initiate`  
  - Accepts: `dealerId`, `amount`, `method (UPI/Card/NetBanking)`  
  - Saves transaction with status `PENDING`  
  - Auto-updates status → `SUCCESS` after 5 seconds (simulated callback)  
- (Bonus) Secured with JWT authentication  
- Deliverables:  
  - API endpoints with sample requests/responses  
  - PostgreSQL transaction table  


## Stack
- Java 17
- Spring Boot 3.5.5
- Build: maven

## Quickstart

### 1) Run the database (optional)
If you do not have a database locally, a Docker Compose file for PostgreSQL is provided under `src/main/resources/db/docker-compose.yml`.  
Start it:

```bash
cd src/main/resources/db
docker compose up -d
```

Default credentials are defined in the compose file. Update `src/main/resources/application.yml` to match.

### 2) Configure the application
Edit `src/main/resources/application.yml` to set your database connection. For PostgreSQL:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/yourdb
    username: youruser
    password: yourpass
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

To use another database, change the JDBC URL, driver, and credentials accordingly.

### 3) Build and run

#### Using Maven
```bash
./mvnw spring-boot:run
# or
./mvnw clean package
java -jar target/dacinc-*.jar
```

#### Using Gradle
```bash
./gradlew bootRun
# or
./gradlew clean bootJar
java -jar build/libs/dacinc-*.jar
```

Application starts on port 8080 by default.

### 4) Postman collection
Import the Postman collection(s) from:

- `src/main/resources/postman/Dacinc.postman_collection.json`

In Postman, set the `baseUrl` variable to `http://localhost:8080` unless configured otherwise.

## Project layout

```
dacinc/
├─ pom.xml | build.gradle[.kts]
├─ src/
│  ├─ main/
│  │  ├─ java/               # source code
│  │  │  └─ ... in.namanarora.dacinc.DacincApplication
│  │  └─ resources/
│  │     ├─ application.yml  # configuration
│  │     ├─ postman/         # Postman collections
│  │     └─ db/
│  │        └─ docker-compose.yml  # Postgres for local dev
│  └─ test/                  # tests
```

## Common commands

```bash
# Format check
./mvnw -q -DskipTests package || ./gradlew -q build -x test

# Run tests
./mvnw test || ./gradlew test
```

## Troubleshooting

- Port in use: change `server.port` in `application.yml`.
- DB connection errors: verify container is up, credentials, and JDBC URL.
- Migrations: integrate Flyway or Liquibase if needed.

## Notes

- Docker compose file is not present yet.
- If using a different DB engine, only `application.yml` changes are needed.
