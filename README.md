# VitalCare — Java / Spring Boot / MySQL rebuild

**Status: Module 1 of 6 (foundation, auth, dashboard).** Not yet compiled or run — see "Verification" below.

## Run locally
1. Install JDK 21, Maven 3.9+, MySQL 8.
2. Database is created automatically (`createDatabaseIfNotExist=true`). Set credentials if not root/root:
   `export DB_USERNAME=... DB_PASSWORD=...` (or edit `application.properties`).
3. `mvn spring-boot:run` then open http://localhost:8080
4. Demo login (local only): `demo@vitalcare.local` / `Demo@1234`.
   Set `vitalcare.demo-user.enabled=false` and `vitalcare.demo-data.enabled=false` for any non-local use.

## Built so far
Maven/pom, MySQL config, all 16+ JPA entities, repositories, Spring Security (BCrypt, CSRF, form login/logout),
registration + validation, DB-driven dashboard, seeded doctors/medicines, sample-data labelling.

## Remaining modules
2 Doctors + appointments + WebRTC | 3 Prescriptions + ZXing QR | 4 Reminders + scheduler |
5 Medicine cart/orders/subscription | 6 Profile + tests + visual pass against reference.
