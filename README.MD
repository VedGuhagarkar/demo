# JWT Authentication & Role-Based Authorization – Spring Boot

## Description
This project implements a secure authentication and authorization system using
Spring Boot, Spring Security, JWT, and MongoDB. It supports role-based access
control using method-level security.

##  Tech Stack
- Java 17
- Spring Boot
- Spring Security
- MongoDB
- JWT (JSON Web Tokens)
- Maven

## Features
- User registration with password encryption
- Login with JWT token generation
- Stateless authentication
- Role-based authorization (USER / ADMIN)
- Method-level security using @PreAuthorize

## API Endpoints

### Public Endpoints
- POST `/api/demo/register`
- POST `/api/demo/login`

### Protected Endpoints
- GET `/api/test/protected` (Any authenticated user)
- GET `/api/test/admin` (ADMIN only)

##   Authorization Header
Authorization: Bearer <JWT_TOKEN>

## How to Run
1. Start MongoDB
2. Run the Spring Boot application
3. Use Postman to test APIs

##  Author
Ved Guhagarkar
