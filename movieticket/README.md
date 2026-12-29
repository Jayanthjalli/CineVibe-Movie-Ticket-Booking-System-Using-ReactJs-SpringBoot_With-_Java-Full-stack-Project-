# Movie Ticket Booking — React + Spring Boot + MySQL

This is the converted full-stack version of the supplied Thymeleaf application. The Thymeleaf templates (`index`, `movies`, `movie-form`, `bookings`, `booking-form`) and MVC form controllers are replaced by a React UI and JSON REST controllers. The existing Movie/Booking domain and booking rules are retained.

## Stack
- React 19 + JavaScript + Vite
- Spring Boot 3.5.3 + Spring Web + Spring Data JPA + Bean Validation
- MySQL 8

## 1. Configure MySQL
Make sure MySQL is running. The default settings in `src/main/resources/application.properties` are username `root`, password `root`, database `movie_booking`. Change the password to match your local MySQL installation, or set environment variables `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

```sql
CREATE DATABASE IF NOT EXISTS movie_booking;
```

Hibernate creates/updates the `movies` and `bookings` tables using `spring.jpa.hibernate.ddl-auto=update`.

## 2. Run in development mode (two terminals)
Terminal 1 — from this project folder:

```powershell
.\mvnw.cmd spring-boot:run
```

Terminal 2 — from the `frontend` folder:

```powershell
npm install
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` requests to Spring Boot at `http://localhost:8080`, so the React code can use relative `/api` URLs.

## 3. Build and run as one application (one port)
From the project folder, in PowerShell:

```powershell
.\build-frontend.ps1
.\mvnw.cmd clean spring-boot:run
```

Then open `http://localhost:8080`. The React production build is copied to Spring Boot's `src/main/resources/static` directory.

## 4. REST endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/movies` | List movies |
| GET | `/api/movies/{id}` | Get one movie |
| POST | `/api/movies` | Add a movie |
| PUT | `/api/movies/{id}` | Update a movie |
| DELETE | `/api/movies/{id}` | Delete a movie (blocked if bookings exist) |
| GET | `/api/bookings` | List bookings |
| POST | `/api/bookings` | Book tickets and reduce available seats |
| DELETE | `/api/bookings/{id}` | Cancel booking and restore seats |
| GET | `/api/dashboard` | Dashboard totals |

Movie request JSON fields: `movieName`, `language`, `genre`, `price`, `totalSeats`, `description`, `posterUrl`, `durationMinutes`, `certificate`.

Booking request JSON fields: `customerName`, `mobile`, `seatsBooked`, `movieId`.

## 5. Add a movie
Open the React app, choose **Manage movies** → **Add a movie**, fill in movie title, language, genre, ticket price and total seats, then submit. React sends `POST /api/movies`; Spring validates the JSON and saves the movie through `MovieRepository` into MySQL. `availableSeats` is initialized to `totalSeats`.

## Notes
- The REST API returns JSON; it does not return Thymeleaf view names.
- `CorsConfig` allows the Vite development origins. Vite's proxy is also configured for `/api`.
- Backend error responses include a `message` field for validation and business-rule errors.
