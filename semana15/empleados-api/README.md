# empleados-api

API REST de empleados con Clean Architecture y DDD.

## Capas

    presentation   -> controllers REST y manejo de errores
    application    -> servicio, DTOs, mapper
    domain         -> Employee, Salary, interfaz EmployeeRepository
    infrastructure -> entidad JPA y adaptador del repositorio

Las dependencias van hacia adentro: presentation -> application -> domain <- infrastructure.

## Decision de diseno

El dominio no importa JPA. La interfaz EmployeeRepository vive en domain y el adaptador
JpaEmployeeRepository, en infrastructure, la implementa. Asi el negocio no depende del framework
y se puede cambiar la base de datos sin tocar el dominio.

## Endpoints

- GET /api/empleados
- GET /api/empleados/{id}
- POST /api/empleados
- PUT /api/empleados/{id}
- DELETE /api/empleados/{id}

## Como ejecutar

    .\mvnw clean test
    .\mvnw spring-boot:run