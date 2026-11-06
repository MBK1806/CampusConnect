# CampusConnect

CampusConnect is a student activity management system built with Spring Boot. Students can browse and join clubs and register for events, club managers can run their clubs and events, and admins can oversee everything. It includes a REST API and a simple web interface served by the same application.

## Features

**Students**
- Browse and search clubs, and join or leave them
- Browse upcoming events, filter by keyword, date or club
- Register for and unregister from events (full and past events are blocked)
- See all of their registered events

**Club managers**
- Create, edit and delete their own clubs
- Create, edit and delete events for their clubs
- View the list of participants registered for each event

**Admins**
- View statistics (total students, clubs and events)
- View all users and deactivate accounts
- Delete any club or event

Other:
- Role-based access (`STUDENT`, `MANAGER`, `ADMIN`) enforced in the service layer
- Input validation with clear JSON error messages (404, 403, 400, 409)
- In-memory H2 database seeded on startup

## Tech stack

- Java 17 or newer
- Spring Boot 3.2 (Spring Web, Spring Data JPA, Bean Validation)
- H2 in-memory database
- Maven
- HTML, CSS and vanilla JavaScript for the front end

## Project structure

```
src/main/java/com/aub/campusconnect/
├── config/        CORS configuration
├── controller/    REST controllers (users, clubs, events, registrations, memberships)
├── dto/           Request objects with validation rules
├── entity/        JPA entities (User, Club, Event, EventRegistration, ClubMembership)
├── exception/     Custom exceptions and the global error handler
├── repository/    Spring Data repositories
└── service/       Business logic and permission checks

src/main/resources/
├── static/        login.html and the student, manager and admin dashboards
├── application.properties
└── data.sql       Seed data loaded on every startup
```

## Getting started

### Prerequisites

- JDK 17 or newer (`java -version` to check)
- Git

Maven does not need to be installed separately if the project includes the Maven wrapper (`mvnw`).

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git
cd YOUR-REPO-NAME
```

### 2. Run the application

**With the Maven wrapper (macOS / Linux):**

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Or from Eclipse / STS:** import the project as an existing Maven project, then right-click `CampusConnectApplication.java` and choose **Run As > Java Application** (or **Spring Boot App**).

When it starts you will see `Started CampusConnectApplication` in the console.

### 3. Open the app

Go to http://localhost:8080/ and log in.

The seeded accounts (usernames, passwords and roles) are defined in `src/main/resources/data.sql`. You can also create a new student account through the registration endpoint (`POST /api/users/register`).

### Database console

The H2 console is available at http://localhost:8080/h2-console

| Setting | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:campusconnect` |
| User | `SA` |
| Password | (leave empty) |

The database lives in memory, so all data resets every time the application restarts and `data.sql` is loaded again.

## API overview

All endpoints are under `/api`. Errors return JSON such as `{"status":409,"error":"Conflict","message":"Event is full!"}`.

### Users

| Method | Endpoint | Description |
|---|---|---|
| POST | `/users/register` | Register a new student |
| POST | `/users/login` | Log in with username and password |
| GET | `/users?adminId=` | List all users (admin) |
| GET | `/users/count?userId=` | Active student count (admin) |
| GET | `/users/{id}` | Get one user |
| PATCH | `/users/{id}/deactivate?adminId=` | Deactivate a user (admin) |

### Clubs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/clubs` | List all clubs |
| GET | `/clubs/{id}` | Get one club |
| GET | `/clubs/search?name=` | Search clubs by name |
| GET | `/clubs/manager/{managerId}` | Clubs run by a manager |
| GET | `/clubs/count?userId=` | Total clubs (admin) |
| POST | `/clubs` | Create a club (manager) |
| PUT | `/clubs/{id}` | Update a club (its manager or admin) |
| DELETE | `/clubs/{id}?userId=` | Delete a club (its manager or admin) |

### Events

| Method | Endpoint | Description |
|---|---|---|
| GET | `/events?clubId=&date=&keyword=` | Upcoming events with optional filters |
| GET | `/events/{id}` | Get one event |
| GET | `/events/count?userId=` | Total events (admin) |
| POST | `/events?managerId=` | Create an event (club manager or admin) |
| PUT | `/events/{id}?managerId=` | Update an event |
| DELETE | `/events/{id}?userId=` | Delete an event |

### Event registrations

| Method | Endpoint | Description |
|---|---|---|
| GET | `/eventRegistration` | All registrations |
| GET | `/eventRegistration/student/{studentId}` | A student's registrations |
| GET | `/eventRegistration/event/{eventId}` | Participants of an event (the club's manager, passed as a query parameter) |
| POST | `/eventRegistration?studentId=&eventId=` | Register for an event |
| DELETE | `/eventRegistration?studentId=&eventId=` | Cancel a registration |

### Club memberships

| Method | Endpoint | Description |
|---|---|---|
| GET | `/clubMembership/student/{studentId}` | Clubs a student has joined |
| POST | `/clubMembership?studentId=&clubId=` | Join a club |
| DELETE | `/clubMembership?studentId=&clubId=` | Leave a club |

## Running the tests

```bash
./mvnw test
```

## Known limitations

This project was built for learning and is not production-ready:

- Passwords are stored in plain text.
- There is no real authentication. The user ID sent in each request is trusted, and the dashboards keep the logged-in user in `sessionStorage`.
- Data is lost on restart because the database is in memory.

Possible improvements: Spring Security with hashed passwords and JWT or sessions, a persistent database (PostgreSQL or MySQL), pagination, and automated tests for the service layer.

## Author

Your Name · [GitHub](https://github.com/YOUR-USERNAME)
