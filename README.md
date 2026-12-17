# Lab 11 – Order Management and Monitoring System

## Overview

A Spring Boot-based Order Management application with REST API functionality, MySQL database integration, and application monitoring using Spring Boot Actuator and Spring Boot Admin.

## Project Structure

```text
EAD-Bontu-Kedir-UGR-7760-16/
├── AdminServer/
├── OrderService/
├── README.md
└── .gitignore
```

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Boot Actuator
- Spring Boot Admin
- Maven
- REST API

## Application Architecture

**OrderService**
- Model: Represents order information.
- Repository: Handles database operations.
- Service: Implements business logic.
- Controller: Exposes REST endpoints.

**AdminServer**
- Provides a monitoring dashboard for registered Spring Boot applications.

## Port Configuration

| Component | Port |
|---|---:|
| OrderService | 8081 |
| AdminServer | 8888 |
| MySQL | 3400 |

The MySQL development environment uses port 3400 instead of the default 3306.

## Database Configuration

Database name: `orderdb`

Example JDBC configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3400/orderdb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Replace the placeholder with your own MySQL password.

## API Endpoints

Base URL: `http://localhost:8081/api/orders`

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | `/` | Create an order |
| GET | `/allorders` | Retrieve all orders |
| GET | `/customer/{customerId}` | Find orders by customer |
| GET | `/{id}` | Find order by ID |
| PUT | `/{id}` | Update an order |
| DELETE | `/{id}` | Delete an order |

## Monitoring

Actuator health endpoint:

`http://localhost:8081/actuator/health`
<img width="960" height="540" alt="image" src="https://github.com/user-attachments/assets/ab2bbf7c-f89f-4e73-9c89-fffa70235f1b" />

Spring Boot Admin dashboard:

`http://localhost:8888`
<img width="845" height="259" alt="image" src="https://github.com/user-attachments/assets/52c650f9-a66e-4e5c-b17e-e83308eb5cff" />

## Running the Applications

1. Start the MySQL server.
2. Create the `orderdb` database or allow it to be created automatically.
3. Configure MySQL credentials in OrderService.
4. Run AdminServer.
5. Run OrderService.
6. Open the Admin dashboard to monitor OrderService.
7. Test the REST endpoints using Postman or IntelliJ HTTP Client.




## Author

Bontu Kedir Dore

Enterprise Application Development – Lab 11
