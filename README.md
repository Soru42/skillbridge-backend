# SkillBridge Backend

REST API for **SkillBridge**, a web app that helps students and freshers compare their skills with job descriptions, build a learning roadmap and create a resume.

Frontend repo: [skillbridge](https://github.com/Soru42/skillbridge)
Live demo (frontend only): [skillbridge-olive-three.vercel.app](https://skillbridge-olive-three.vercel.app/)

> **Note:** This backend currently runs locally and is not deployed yet.

## What This Backend Does

- Registers and logs in users with JWT authentication.
- Stores saved jobs, learning tasks and the resume in MongoDB.
- Keeps every user's data separate. A user can only read, update or delete their own data.

## Tech Stack

| Area | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.2.0 |
| Build tool | Maven |
| Database | MongoDB |
| Security | Spring Security, JWT, BCrypt password hashing |
| Validation | Bean Validation with a global exception handler |

## Project Structure

```text
src/main/java/com/skillbridge/skillbridge_backend/
├── controller/   REST controllers (auth, saved jobs, tasks, resume, health)
├── model/        MongoDB documents (User, SavedJob, Task, Resume)
├── repository/   Database access interfaces
├── dto/          Request and response objects (RegisterRequest, LoginRequest, AuthResponse)
├── security/     JwtUtil, JwtAuthFilter, SecurityConfig
├── exception/    GlobalExceptionHandler
└── config/       CORS configuration
```

## Getting Started

### Requirements

- Java 21
- Maven
- MongoDB running locally (MongoDB Compass is optional but useful)

### Run the project

```bash
git clone https://github.com/Soru42/skillbridge-backend.git
cd skillbridge-backend
mvn spring-boot:run
```

You can also open the project in Eclipse or IntelliJ and run the main application class.

The server starts at `http://localhost:8081`. Open `http://localhost:8081/api/health` to check that it is running.

### Environment Variables

`application.properties` reads these values from environment variables and uses local defaults if they are not set.

| Variable | Purpose |
| --- | --- |
| `PORT` | Server port (default 8081) |
| `MONGODB_URI` | MongoDB connection string (default is local MongoDB) |
| `CORS_ORIGINS` | Frontend URL allowed to call the API |
| `JWT_SECRET` | Secret key used to sign JWT tokens |

Always set your own long, random `JWT_SECRET` before deploying. Never commit real passwords or secrets to GitHub.

## API Endpoints

### Public

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/health` | Check that the server is running |
| GET | `/api/status` | Server status |
| POST | `/api/auth/register` | Create an account (name, email, password with 8 to 72 characters) |
| POST | `/api/auth/login` | Log in and receive a JWT token |

### Protected (need a token)

Send the token in every request header:

```text
Authorization: Bearer <your-token>
```

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/saved-jobs` | Get the current user's saved jobs |
| POST | `/api/saved-jobs` | Save a job |
| DELETE | `/api/saved-jobs/{id}` | Delete a saved job |
| GET | `/api/tasks` | Get the current user's learning tasks |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/api/resume` | Get the current user's resume (empty object if none) |
| PUT | `/api/resume` | Create or update the resume |

## Example Requests

**Register**

```json
POST /api/auth/register
{
  "name": "Test User",
  "email": "test@example.com",
  "password": "password123"
}
```

**Login**

```json
POST /api/auth/login
{
  "email": "test@example.com",
  "password": "password123"
}
```

The response contains a JWT token. Use it as a Bearer token for the protected endpoints.

## How Security Works

1. The user registers. The password is hashed with BCrypt before saving.
2. The user logs in and the server returns a signed JWT token.
3. The frontend sends the token with each request.
4. `JwtAuthFilter` checks the token and finds the user's email.
5. Controllers use that email to return only that user's data.

The API is stateless, so the server does not keep sessions.

## Limitations

- Runs locally only. It is not deployed yet.
- No password reset or email verification.
- No automated tests yet.

## Future Scope

- Deploy with MongoDB Atlas and a hosting service
- User profile endpoints
- Unit and integration tests
- Optional AI-powered job description analysis

## Author

**Sourabh Rathod**
B.Tech CSE student, Jawaharlal Institute of Technology

[LinkedIn](https://www.linkedin.com/in/sourabh1142) | [GitHub](https://github.com/Soru42)