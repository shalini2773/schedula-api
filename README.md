# Schedula - Event Management REST API

## Live API
Base URL: https://schedula-api-tbk8.onrender.com

A production-ready REST API built with Spring Boot that allows users to create, manage and register for events with secure JWT authentication.

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Security
- Spring Data JPA
- JWT Authentication
- H2 Database
- Maven

## Features

- User registration and login with JWT authentication
- BCrypt password hashing
- Create, Read, Update, Delete events
- Register and cancel event registrations
- View all registrations for an event
- Role based access control
- Global exception handling
- Clean REST API design

## API Endpoints

### Auth
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/auth/register | Register new user | No |
| POST | /api/auth/login | Login user | No |

### Events
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/events | Create event | Yes |
| GET | /api/events | Get all events | Yes |
| GET | /api/events/{id} | Get event by ID | Yes |
| PUT | /api/events/{id} | Update event | Yes |
| DELETE | /api/events/{id} | Delete event | Yes |
| GET | /api/events/my-events | Get my events | Yes |

### Registrations
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/registrations/{eventId} | Register for event | Yes |
| PUT | /api/registrations/cancel/{eventId} | Cancel registration | Yes |
| GET | /api/registrations/event/{eventId} | Get event registrations | Yes |
| GET | /api/registrations/my-registrations | Get my registrations | Yes |

## How to Run Locally

### Prerequisites
- Java 17
- Maven

### Steps
1. Clone the repository
```bash
   git clone https://github.com/shalini2773/schedula-api.git
```

2. Navigate to project folder
```bash
   cd schedula-api/schedula
```

3. Run the application
```bash
   mvn spring-boot:run
```

4. API is running at
http://localhost:8080

5. H2 Database console available at
http://localhost:8080/h2-console

## Authentication

This API uses JWT Bearer token authentication.

1. Register or login to get your token
2. Add token to every request header like this:
Authorization: Bearer your_token_here

## Project Structure
src/
└── main/
├── java/
│   └── com/
│       └── schedula/
│           ├── controller/
│           ├── service/
│           ├── repository/
│           ├── model/
│           ├── dto/
│           └── security/
└── resources/
└── application.properties

## Developer

Built by Shalini as part of backend development learning journey.
- Upgraded from a console-based JDBC project to a full REST API
- GitHub: github.com/shalini2773