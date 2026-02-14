# BookMyShow

A REST API backend for a movie ticket booking system. Built with **Spring Boot** and **MySQL**. Users can browse movies, shows, theatres, check seat availability, and book/cancel tickets.

---

## Features

- **User Management** – User registration
- **Movies** – Add and manage movies (title, duration, language, rating)
- **Theatres** – Create theatres with name and location
- **Shows** – Create shows for a movie at a theatre (time, price per seat)
- **Seats** – Check available seats for a show
- **Bookings** – Book seats for a show, view booking, cancel booking
- **Global exception handling** – Centralized error responses
- **Validation** – Request validation using Bean Validation (Jakarta)

---

## ER Diagram

![ER Diagram](src/Screenshots/ER%20Diagram.png)

---

## Tech Stack

| Category      | Technology                |
|---------------|---------------------------|
| Language      | Java 17                   |
| Framework     | Spring Boot 4.0.2         |
| ORM           | Spring Data JPA           |
| Database      | MySQL                     |
| Build         | Maven                     |
| Utilities     | Lombok                    |
| Validation    | Jakarta Validation        |

---

## Prerequisites

- **JDK 17** or higher  
- **Maven 3.6+** (or use included Maven Wrapper)  
- **MySQL 8.x** (or compatible)

---

## API Endpoints

### User

| Method | Endpoint              | Description        |
|--------|------------------------|--------------------|
| POST   | `/user/register`       | Register new user  |

### Movies

| Method | Endpoint   | Description   |
|--------|------------|---------------|
| POST   | `/movies`  | Create movie  |

**Request body (JSON):** `title`, `durationMinutes`, `language`, `rating` (optional)

### Theatres

| Method | Endpoint     | Description      |
|--------|--------------|------------------|
| POST   | `/theatres`  | Create theatre   |

**Request body (JSON):** `name`, `location`

### Shows

| Method | Endpoint           | Description                    |
|--------|--------------------|--------------------------------|
| POST   | `/shows?movieId=&theatreId=` | Create show (body: showTime, pricePerSeat) |
| GET    | `/shows/movie?name=`        | Get shows by movie name       |

### Seats

| Method | Endpoint                  | Description           |
|--------|---------------------------|------------------------|
| GET    | `/seats/available/{showId}` | Get available seats for show |

### Bookings

| Method | Endpoint                    | Description           |
|--------|-----------------------------|------------------------|
| GET    | `/bookings/{bookingId}`     | Get booking by ID     |
| POST   | `/bookings/{userId}/{showId}` | Book seats (body: array of seatIds) |
| PUT    | `/bookings/cancel/{bookingId}` | Cancel booking      |

---

## Project Structure

```
src/main/java/kunal/bookmyshow/
├── BookmyshowApplication.java    # Main entry point
├── config/                        # App configuration
├── controller/                    # REST controllers
│   ├── BookingController.java
│   ├── MovieController.java
│   ├── ShowController.java
│   ├── SeatController.java
│   ├── TheatreController.java
│   └── UserController.java
├── dto/                           # Data transfer objects
├── entity/                        # JPA entities
│   ├── Booking.java
│   ├── Movie.java
│   ├── Show.java
│   ├── Seat.java
│   ├── Theatre.java
│   ├── Ticket.java
│   └── User.java
├── exception/                     # Custom exceptions & global handler
├── repository/                    # JPA repositories
└── service/                       # Business logic
```

---

## Project Setup

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/bookmyshow.git
cd bookmyshow
```

### 2. Create MySQL database

Create the database in MySQL and (optionally) set up a user:

```sql
CREATE DATABASE bookmyshow;
-- Optional: create user and grant privileges
-- CREATE USER 'bookmyshow_user'@'localhost' IDENTIFIED BY 'your_password';
-- GRANT ALL PRIVILEGES ON bookmyshow.* TO 'bookmyshow_user'@'localhost';
-- FLUSH PRIVILEGES;
```

### 3. Configure application

Add your MySQL configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookmyshow
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

**Note:** Use environment variables or a secret manager for passwords and other sensitive values in production; do not commit them to the repo.

### 4. Run the application

**Maven Wrapper (recommended):**

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

**If Maven is installed on your system:**

```bash
mvn clean install
mvn spring-boot:run
```

The server will start at **http://localhost:8080** by default.

---

## Database

- JPA uses `ddl-auto=update`, so tables will be auto-created or updated when the application runs.  
- For production, it is recommended to use `ddl-auto=validate` or migrations (e.g. Flyway/Liquibase).

---
**Note:** Add your database password in `application.properties`. This file may already be tracked when pushing to the repo; if you need to change the password, add `application.properties` to `.gitignore` and use a local copy, or configure via environment variables.
