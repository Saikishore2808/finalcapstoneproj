# NMS Cinemas - Online Movie Ticket Booking System

A full-stack capstone project for online movie ticket booking (Entertainment Domain).

## Modules

### movie-booking-frontend (Angular 21)
- Browse movies, filter by genre/language, search
- User registration & login with JWT authentication
- Seat selection with interactive seat map
- Payment processing & ticket generation
- My Bookings with cancel functionality
- Admin dashboard (CRUD for movies, theatres, shows)

### movie-booking-backend (Spring Boot 3.2.5)
- REST API with Spring Security + JWT
- MySQL database with JPA/Hibernate
- Role-based access (USER / ADMIN)
- CORS configured for Angular frontend

## Tech Stack
- **Frontend:** Angular 21, TypeScript, Signals, Zoneless Change Detection
- **Backend:** Spring Boot 3.2.5, Java 17, Spring Security, JWT
- **Database:** MySQL 8
- **DevOps:** Docker, Jenkins

## Setup

### Backend
```bash
cd movie-booking-backend
mvn spring-boot:run
```
Runs on http://localhost:8080

### Frontend
```bash
cd movie-booking-frontend
npm install
ng serve
```
Runs on http://localhost:4200

## Default Credentials
- **Admin:** admin@nmscinemas.com / admin123
- **User:** john@example.com / user123
