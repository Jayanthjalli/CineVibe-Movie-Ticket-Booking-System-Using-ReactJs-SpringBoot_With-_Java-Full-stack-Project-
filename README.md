**# CineVibe - Movie Ticket Booking System

A full-stack Movie Ticket Booking application built using **React.js, JavaScript, Spring Boot REST API, and MySQL**. The application allows users to browse movies, manage movie details, book tickets, and manage bookings.

## Technologies Used

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Vite
- Lucide React Icons

### Backend
- Java 21
- Spring Boot
- Spring Boot REST API
- Spring Data JPA
- Hibernate
- Maven

### Database
- MySQL

## Features

- View available movies.
- Search and browse movies.
- Add new movies.
- Update movie information.
- Delete movies.
- Book movie tickets.
- Select the number of seats.
- Automatically update available seats after booking.
- Cancel existing bookings.
- Automatically restore seats after cancellation.
- View booking details.
- Dashboard with movie and booking information.

## Project Structure


Movie-Ticket-Booking/
│
├── frontend/
│   ├── src/
│   │   ├── main.jsx
│   │   └── style.css
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
│
├── src/
│   └── main/
│       ├── java/com/example/movieticket/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── entity/
│       │   ├── repository/
│       │   ├── service/
│       │   └── MovieticketApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
├── README.md
└── build-frontend.ps1

## Prerequisites

Install the following before running the project:

- Java JDK 21
- Node.js and npm
- MySQL Server 8 or later
- Git
- IDE such as IntelliJ IDEA or VS Code

## Database Configuration

1. Start your MySQL server.
2. Create a database:


CREATE DATABASE movie_booking;


3. Configure your database credentials in:

src/main/resources/application.properties`


spring.datasource.url=jdbc:mysql://localhost:3306/movie_booking?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false


Update the username and password according to your local MySQL configuration.

## How to Run the Project

### 1. Clone the Repository


git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME.git


Navigate into the project:


cd YOUR_REPOSITORY_NAME


### 2. Start the Spring Boot Backend

From the project root directory, run:

**Windows:**


.\mvnw.cmd spring-boot:run


**Mac/Linux:**


./mvnw spring-boot:run


Backend runs at:


http://localhost:8080


### 3. Start the React Frontend

Open another terminal:


cd frontend
npm install
npm run dev


Frontend runs at:


http://localhost:5173


Open the frontend URL in your browser.

## REST API Endpoints

### Movie APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/movies` | Get all movies |
| GET | `/api/movies/{id}` | Get movie by ID |
| POST | `/api/movies` | Add a new movie |
| PUT | `/api/movies/{id}` | Update movie |
| DELETE | `/api/movies/{id}` | Delete movie |

### Booking APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/bookings` | Get all bookings |
| POST | `/api/bookings` | Book movie tickets |
| DELETE | `/api/bookings/{id}` | Cancel a booking |

### Dashboard API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/dashboard` | Get dashboard information |

## Application URLs

| Application | URL |
|---|---|
| React Frontend | http://localhost:5173 |
| Spring Boot Backend | http://localhost:8080 |
| Movie REST API | http://localhost:8080/api/movies |
| Booking REST API | http://localhost:8080/api/bookings |

## Application Workflow

1. The user opens the React frontend.
2. React sends HTTP requests to the Spring Boot REST API.
3. Spring Boot processes requests through controllers and services.
4. Spring Data JPA communicates with the MySQL database.
5. The backend returns JSON responses.
6. React displays the updated information.

## Future Enhancements

- User registration and login.
- Spring Security authentication.
- Admin and customer roles.
- Online payment integration.
- Movie showtime and theatre management.
- Booking confirmation and ticket generation.
- Email notifications.

## Author

**Jayanth Jalli**


---

**Note:** This project is developed for learning and demonstration purposes using React.js, Spring Boot REST APIs, and MySQL.**
