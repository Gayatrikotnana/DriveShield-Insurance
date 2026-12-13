# DriveShield – Vehicle Insurance Management System

A full-stack vehicle insurance management application built using **Java, Spring Boot Microservices, React, and MySQL**.

DriveShield simplifies the vehicle insurance process, including customer registration, vehicle and driver management, insurance quotations, policy generation, payments, policy history, and cancellation.

### Key Features
- Customer Registration and Login
- Vehicle Information Management
- Driver Information Management
- Insurance Premium Calculation
- Policy Creation and Management
- Online Payment Workflow
- Insurance History
- Policy Cancellation

### Technology Stack
- **Backend:** Java 21, Spring Boot, Spring Data JPA, REST APIs
- **Frontend:** React.js, JavaScript, HTML, CSS
- **Database:** MySQL
- **API Documentation:** Swagger / OpenAPI
- **API Testing:** Postman
- **Build Tool:** Maven
- **Version Control:** Git and GitHub

### Architecture
The application follows a microservices-based architecture with six independent backend services and a React frontend.

### Developer
Gayatri Kotnana

## Project Overview

DriveShield Insurance allows customers to manage vehicle insurance through a digital application. It supports customer registration, vehicle and driver information, insurance premium calculation, policy generation and payment processing.

## Technology Stack

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- VS Code

### Backend
- Java 21
- Spring Boot
- Spring Boot Microservices
- Spring Data JPA
- REST APIs
- Maven
- IntelliJ IDEA

### Database
- MySQL

### API Testing and Documentation
- Postman
- Swagger / OpenAPI

### Version Control
- Git
- GitHub

## Project Architecture

The application follows a microservices architecture.

### Frontend
React.js application communicates with backend services through REST APIs.

### Backend Microservices

| Microservice | Port |
|---|---:|
| Vehicle Service | 8088 |
| Driver Service | 8089 |
| Customer Service | 8090 |
| Quote Service | 8091 |
| Policy Service | 8092 |
| Payment Service | 8093 |

## Application Workflow

1. Customer Registration
2. Vehicle Information
3. Driver Information
4. Insurance History
5. Premium Calculation
6. Application Review
7. Payment Processing
8. Policy Generation

## Project Structure

```text
DriveShield-Insurance/
│
├── frontend/
│   └── insurance-frontend/
│
├── backend/
│   ├── vehicle-service/
│   ├── driver-service/
│   ├── customer-service/
│   ├── quote-service/
│   ├── policy-service/
│   └── payment-service/
│
├── .gitignore
└── README.md
```

## Running the Application

### Frontend

```bash
cd frontend/insurance-frontend
npm install
npm run dev
```

### Backend

Open each Spring Boot microservice in IntelliJ IDEA and run its main application class.

Configure the required MySQL database and application properties before starting each service.

## Swagger API Documentation

Each microservice provides its own Swagger UI.

| Service | Swagger URL |
|---|---|
| Vehicle | http://localhost:8088/swagger-ui/index.html |
| Driver | http://localhost:8089/swagger-ui/index.html |
| Customer | http://localhost:8090/swagger-ui/index.html |
| Quote | http://localhost:8091/swagger-ui/index.html |
| Policy | http://localhost:8092/swagger-ui/index.html |
| Payment | http://localhost:8093/swagger-ui/index.html |

## API Testing

REST APIs are tested using:
- Swagger UI
- Postman

## Version Control

Git and GitHub are used for source code management and project version control.

---

**Project Name:** DriveShield Insurance Management System  
**Architecture:** Microservices  
**Backend:** Java + Spring Boot  
**Frontend:** React.js  
**Database:** MySQL
