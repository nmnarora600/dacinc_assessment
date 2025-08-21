# dacinc

Spring Boot application.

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
