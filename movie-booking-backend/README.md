# NMS Cinemas - Online Movie Ticket Booking System

A full-stack web application for online movie ticket booking built with **Angular** (frontend) and **Spring Boot** (backend), using **MySQL** as the database.

## Domain: Entertainment

NMS Cinemas is a chain of single screen theatres that screen movie shows of different genres and languages at genuine prices.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | Angular 21, TypeScript |
| Backend | Java 17, Spring Boot 3.2 |
| Database | MySQL |
| Authentication | JWT (JSON Web Tokens) |
| Containerization | Docker |
| CI/CD | Jenkins |
| Cloud | AWS EC2 |

---

## Project Structure

```
movie-booking-frontend/         # Angular Frontend
├── src/app/
│   ├── home/                   # Landing page with featured movies
│   ├── login/                  # User login
│   ├── register/               # User registration
│   ├── movies/                 # Movie listing with filters (genre, language)
│   ├── seat-selection/         # Interactive seat selection
│   ├── payment/                # Dummy payment gateway
│   ├── ticket/                 # Booking confirmation ticket
│   ├── my-bookings/            # User booking history
│   ├── admin-login/            # Admin authentication
│   ├── admin-dashboard/        # Admin CRUD (movies, theatres, shows)
│   ├── auth.service.ts         # Authentication service
│   ├── movie.service.ts        # Movie API service
│   ├── theatre.service.ts      # Theatre API service
│   ├── booking.service.ts      # Booking & Show API service
│   └── admin.guard.ts          # Auth & Admin route guards
├── Dockerfile
└── Jenkinsfile

movie-booking-backend/          # Spring Boot Backend
├── src/main/java/com/nmscinemas/moviebooking/
│   ├── model/                  # JPA Entities (User, Movie, Theatre, Show, Booking)
│   ├── repository/             # Spring Data JPA Repositories
│   ├── service/                # Business Logic Services
│   ├── controller/             # REST Controllers
│   ├── config/                 # Security, JWT, CORS, Data Seeder
│   └── dto/                    # Data Transfer Objects
├── src/main/resources/
│   ├── application.properties  # App configuration
│   └── schema.sql              # Database schema reference
├── Dockerfile
└── Jenkinsfile
```

---

## Features

### End User Features
- User Registration and Login
- Browse movies with genre and language filters
- Search movies by title
- View available shows (theatre, date, time, price)
- Interactive seat selection with real-time availability
- Dummy payment gateway for ticket booking
- View booking confirmation ticket
- View all bookings with cancel option
- View upcoming movies

### Admin Features
- Separate admin login with role-based access
- Add, edit, delete Movies
- Add, edit, delete Theatres
- Add, delete Shows (assign movies to theatres with date/time/price)
- View all bookings

---

## Setup Instructions

### Prerequisites
- Node.js 20+
- Java 17+
- Maven 3.9+
- MySQL 8.0+

### Database Setup
1. Install MySQL and start the service
2. Create a database (auto-created by Spring Boot):
   ```sql
   CREATE DATABASE nms_cinemas;
   ```
3. Update credentials in `movie-booking-backend/src/main/resources/application.properties`

### Backend Setup
```bash
cd movie-booking-backend
mvn clean install
mvn spring-boot:run
```
Backend runs at: `http://localhost:8080`

### Frontend Setup
```bash
cd movie-booking-frontend
npm install
ng serve
```
Frontend runs at: `http://localhost:4200`

---

## Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@nmscinemas.com | admin123 |
| User | john@example.com | user123 |

---

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/register | User registration |
| POST | /api/auth/login | User login |
| POST | /api/auth/admin/login | Admin login |

### Movies (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/movies | Get all movies |
| GET | /api/movies/{id} | Get movie by ID |
| GET | /api/movies/filter?genre=&language= | Filter movies |
| GET | /api/movies/search?query= | Search movies |
| GET | /api/movies/upcoming | Get upcoming movies |

### Shows (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/shows | Get all shows |
| GET | /api/shows/movie/{movieId} | Get shows by movie |

### Bookings (Authenticated)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/bookings | Create booking |
| GET | /api/bookings/my | Get user bookings |
| GET | /api/bookings/{id} | Get booking by ID |
| PUT | /api/bookings/{id}/cancel | Cancel booking |

### Admin (Admin Role Required)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/admin/movies | Add movie |
| PUT | /api/admin/movies/{id} | Update movie |
| DELETE | /api/admin/movies/{id} | Delete movie |
| POST | /api/admin/theatres | Add theatre |
| PUT | /api/admin/theatres/{id} | Update theatre |
| DELETE | /api/admin/theatres/{id} | Delete theatre |
| POST | /api/admin/shows | Add show |
| DELETE | /api/admin/shows/{id} | Delete show |

---

## Docker

### Build & Run with Docker

```bash
# Backend
cd movie-booking-backend
docker build -t movie-booking-backend .
docker run -p 8080:8080 movie-booking-backend

# Frontend
cd movie-booking-frontend
docker build -t movie-booking-frontend .
docker run -p 80:80 movie-booking-frontend
```

---

## Jenkins CI/CD Pipeline

Both projects include `Jenkinsfile` with stages:
1. Checkout
2. Build
3. Test
4. Package
5. Docker Build
6. Docker Push
7. Deploy to EC2

---

## AWS Deployment

1. Launch EC2 Instances (Amazon Linux 2)
2. Install Docker and Jenkins on EC2
3. Configure Jenkins with GitHub webhooks
4. Run Jenkins pipelines for automated deployment
