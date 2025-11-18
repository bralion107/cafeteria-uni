# Cafetería Uni (MySQL por defecto + Maven Wrapper)

## MySQL local
```sql
CREATE DATABASE IF NOT EXISTS cafe CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'cafe'@'localhost' IDENTIFIED BY 'cafe123';
GRANT ALL PRIVILEGES ON cafe.* TO 'cafe'@'localhost';
FLUSH PRIVILEGES;
```

## Ejecutar sin instalar Maven
Windows:
```bat
mvnw.cmd spring-boot:run
```
Mac/Linux:
```bash
./mvnw spring-boot:run
```

La app corre en http://localhost:8080
