# ClubLink React frontend

The React application is in `frontend/`. It uses the existing Spring Boot application on port 8080.

## Run the backend
1. Open the project root in VS Code.
2. Configure `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` in `src/main/resources/application.properties` for your local MySQL database.
3. Make sure the database and the tables expected by the existing project are available.
4. Run `mvn spring-boot:run` from the project root.

## Run the React frontend
1. Install Node.js (LTS).
2. Open a terminal in the `frontend` folder.
3. Run `npm install`.
4. Copy `.env.example` to `.env` if your backend is not at `http://localhost:8080`, then update `VITE_API_URL`.
5. Run `npm run dev` and open the URL printed by Vite (normally `http://localhost:5173`).

## Backend integration
- Existing authentication endpoints are reused: `POST /auth/login` and `POST /auth/register`.
- Existing event listing endpoint is reused: `GET /events`.
- `FrontendApiController` adds JSON endpoints for `GET /api/clubs`, `GET /api/members`, and `POST /api/events`.
- The frontend uses the existing data model fields for members, clubs and events.

## Notes
The original Thymeleaf templates and Spring MVC routes are retained. The React UI is a separate frontend. The original authentication implementation compares stored passwords directly; do not deploy this sample as-is for production without adding password hashing, authorization, validation and role-based access control. Faculty dashboard data is still managed by the existing SQL-backed application; the React member/club/event lists depend on the configured database.
