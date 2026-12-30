# springboot-jpa

This is a Spring Boot and JPA learning project. It demonstrates:

- Spring Boot application startup and profiles
- Jakarta Persistence entities and lifecycle callbacks
- Hibernate object-relational mapping
- A one-to-one `User` / `UserProfile` relationship
- Spring Data JPA derived query methods and JPQL queries
- The lower-level JPA `EntityManager` API
- Lombok-generated constructors, accessors, and entity methods

It is intentionally a persistence exercise, not yet a complete REST application. There are currently no controllers or service-layer endpoints.

## Requirements

- JDK 25 or newer
- Maven, or the included Maven Wrapper

## Run the tests

The tests use an in-memory H2 database and do not require MySQL:

```powershell
.\mvnw.cmd test
```

The tests cover application startup, Spring Data query methods, JPQL queries, bulk updates, and the `EntityManager` DAO.

## Run locally without MySQL

The default profile is `local`, which uses an in-memory H2 database:

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts on `http://localhost:8080`. It has no application endpoints yet, but the H2 console is available at `http://localhost:8080/h2-console` while the application is running.
The local profile also inserts three example users and profiles for exploration.

Use these H2 console values:

- JDBC URL: `jdbc:h2:mem:localdb`
- User name: `sa`
- Password: leave empty

## Run with MySQL

The existing development profile expects MySQL on port `3307`:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

It currently uses database `springboot_jpa` and the local credentials configured in `application-dev.properties`. The development profile uses `ddl-auto=create`, so it recreates the schema on startup. Do not use that profile for important data.

## Project structure

- `entity/User.java` and `entity/UserProfile.java`: persistent entities
- `repo/UserRepository.java`: Spring Data JPA repository
- `dao/UserDao.java` and `dao/UserDaoImpl.java`: explicit `EntityManager` example
- `src/test`: H2-backed persistence tests

## References

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Initializr](https://start.spring.io/)
- [Jakarta Persistence entities](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#entities)
- [Hibernate ORM](https://hibernate.org/orm/)
- [Spring Data JPA query methods](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html)
- [Project Lombok features](https://projectlombok.org/features/)
