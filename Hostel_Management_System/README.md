# Hostel Management System

Spring Boot 3.5 (Java 21) + Spring Data JPA + MySQL 8, with a Bootstrap 5 dashboard served by the same app.

## Run
1. Make sure MySQL is running. DB `hostel_management_db` is created automatically.
2. Default login in `src/main/resources/application.properties` is root / root. Change it there, or set env vars DB_USERNAME and DB_PASSWORD.
3. STS/Eclipse: Import > Existing Maven Project > run `HostelManagementSystemApplication`.
   Terminal: `mvn spring-boot:run`
4. Open http://localhost:8080/  (open it from this URL, not by double-clicking index.html)

No MySQL? `mvn spring-boot:run -Dspring-boot.run.profiles=h2` (in-memory DB).

## REST API  (base: /api/v1/hostel-students)
POST / | GET / | GET /{id} | PUT /{id} | DELETE /{id} | GET /search?name= | GET /room/{room} | GET /summary
