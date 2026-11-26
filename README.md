# Spring Boot Microservices

## Project Overview
This project demonstrates communication between two independent microservices using Spring Boot.

### 1. Customer Service
- Built with Spring Boot and MongoDB.
- Runs on port `8080`.
- Manages customer information.
- Supports creating, viewing, searching, and deleting customers.

### 2. Order Service
- Built with Spring Boot and MySQL.
- Runs on port `8081`.
- Manages customer orders.
- Communicates with Customer Service using REST API.
- Checks customer information before processing orders.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Spring Data MongoDB
- MySQL
- MongoDB
- REST API
- Postman
- Maven

## Project Structure

```text
Spring-Microservices/
│
├── customer-service/
│   └── src/
│
├── order-service/
│   └── src/
│
└── README.md
```

## Configuration

### Customer Service
Configure MongoDB in `application.properties`.

### Order Service
Configure MySQL in `application.properties`.

Set your database password using the `DB_PASSWORD` environment variable.

## Running the Project

1. Start MongoDB.
2. Start MySQL.
3. Run Customer Service on port `8080`.
4. Run Order Service on port `8081`.

## API Endpoints

### Customer Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/customers` | Create customer |
| GET | `/customers` | Get all customers |
| GET | `/customers/{id}` | Get customer by ID |
| PUT | `/customers/{id}` | Update customer |
| DELETE | `/customers/{id}` | Delete customer |

### Order Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Create order |
| GET | `/orders` | Get all orders |
| GET | `/orders/{id}` | Get order by ID |
| GET | `/orders/customer/{customerId}` | Get orders by customer |
| DELETE | `/orders/{id}` | Delete order |

## Testing
The APIs can be tested using Postman.
<img width="960" height="540" alt="image" src="https://github.com/user-attachments/assets/70881e23-91c3-48f5-9d1d-57ac4d37c73c" />
<img width="960" height="540" alt="image" src="https://github.com/user-attachments/assets/9ce33974-3e7b-4ce4-874e-57dc560f60c8" />


## Author
Bontu Kedir

