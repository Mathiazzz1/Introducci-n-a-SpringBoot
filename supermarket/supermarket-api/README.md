# Supermarket API

Proyecto Spring Boot para gestionar sucursales, productos, ventas y reportes básicos.

## Requisitos

- Java 17
- Maven
- PostgreSQL

## Configuración

1. Crear una base de datos llamada `supermarket_db` en PostgreSQL.
2. Editar `src/main/resources/application.properties` con el usuario y contraseña correctos.
3. Ejecutar en la raíz del proyecto:

   mvn spring-boot:run

La API quedará disponible en `http://localhost:8080/api/v1`.

## Endpoints principales

- Sucursales: `/api/v1/branches`
- Productos: `/api/v1/products`
- Ventas: `/api/v1/sales`
- Reportes: `/api/v1/reports`
