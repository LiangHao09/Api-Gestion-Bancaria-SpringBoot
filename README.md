# API Banco - Adaptación del Curso ONE Alura

## Descripción
API REST para gestionar clientes, cuentas y transacciones bancarias. Basado en Spring Boot y JPA.

## Requisitos
- Java 21
- Maven

## Instrucciones para Ejecutar
1. Clona el repositorio.
2. En la terminal: `mvn clean install`
3. Ejecuta: `mvn spring-boot:run`
4. Accede a http://localhost:8080/h2-console para ver la BD.
5. Prueba endpoints con Postman:
   - POST /clientes: Crear cliente (ver ejemplos arriba).
   - GET /clientes?page=0&size=10: Listar con paginación.
   - POST /cuentas: Crear cuenta para un cliente.
   - POST /transacciones: Registrar transacción (actualiza saldos).
   - DELETE /transacciones/{id}: Eliminar con rollback.

## Notas
- Usa H2 para desarrollo. Cambia a MySQL en production editando application.properties.
- Validaciones y errores se manejan automáticamente.