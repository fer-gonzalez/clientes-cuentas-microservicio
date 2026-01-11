# Microservicio de Gestión de Cuentas Bancarias

Este repositorio contiene la solución al ejercicio técnico de desarrollo de un microservicio REST para la gestión de clientes y cuentas bancarias, implementado con **Spring Boot 3**, **Java 17** y **Arquitectura Hexagonal**.

##  Descripción

El servicio permite gestionar clientes y sus cuentas bancarias, almacenando la información en una base de datos en memoria (H2). Se han seguido los principios de **Clean Code** y la arquitectura de Puertos y Adaptadores (Hexagonal).

## Requisitos Técnicos

* **Java:** 17 o superior
* **Maven:** 3.8+
* **Base de Datos:** H2 (En memoria)

## Cómo ejecutar el proyecto

1.  Clona este repositorio en tu máquina local.
2.  Abre una terminal en la raíz del proyecto (donde está el archivo `pom.xml`).
3.  Ejecuta el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación se iniciará en el puerto **8080**.
* **URL Base:** `http://localhost:8080`
* **Consola H2:** `http://localhost:8080/h2-console`

> **Nota:** La base de datos se inicializa automáticamente con los datos de prueba requeridos mediante scripts SQL al arrancar la aplicación.

## Cómo ejecutar los tests

El proyecto incluye tests de integración para validar todos los endpoints REST utilizando **JUnit 5** y **MockMvc**.

Para ejecutar las pruebas, lanza el siguiente comando:

```bash
mvn test
```

## Documentación de la API

### Clientes

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/clientes` | Obtiene todos los clientes y sus cuentas. |
| **GET** | `/clientes/{dni}` | Obtiene un cliente específico por su DNI. |
| **GET** | `/clientes/mayores-de-edad` | Filtra clientes mayores de 18 años. |
| **GET** | `/clientes/con-cuenta-superior-a/{cantidad}` | Filtra clientes cuyo saldo total acumulado supera la cantidad indicada. |

### Cuentas Bancarias

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **POST** | `/cuentas` | Crea una nueva cuenta. Si el cliente no existe, lo crea automáticamente. |
| **PUT** | `/cuentas/{idCuenta}` | Actualiza el saldo total de una cuenta existente. |

## Ejemplos de uso

### Obtener clientes mayores de edad
```bash
curl -X GET http://localhost:8080/clientes/mayores-de-edad
```

### Crear una nueva cuenta
**URL:** `POST http://localhost:8080/cuentas`
**Body (JSON):**
```json
{
  "dniCliente": "11111111A",
  "tipoCuenta": "NORMAL",
  "total": 50000
}
```

### Actualizar saldo de una cuenta
**URL:** `PUT http://localhost:8080/cuentas/1`
**Body (JSON):**
```json
{
  "total": 180000
}
```