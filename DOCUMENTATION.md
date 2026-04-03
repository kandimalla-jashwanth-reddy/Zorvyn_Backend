# Zorvyn Finance Backend Documentation

## 1. Introduction
The Finance Data Processing and Access Control Backend is a high-performance, secure system designed to manage financial transactions with high precision and granular role-based access control.

## 2. Architecture Overview
The project follows a **Layered Architecture** pattern to ensure separation of concerns and maintainability:

- **Web Layer (Controllers)**: Handles HTTP requests, performs input validation, and maps DTOs.
- **Service Layer**: Contains business logic, manages transactions, and coordinates between repositories.
- **Data Access Layer (Repositories)**: Abstracts database interactions using Spring Data JPA.
- **Domain Layer (Entities)**: Represents the core data models (User, FinancialRecord).
- **Security Layer**: Implements JWT-based authentication and role enforcement.

### Data Flow
`Request -> Controller -> Service -> Repository -> Database`

## 3. Data Model & Precision
### Financial Precision
- **BigDecimal**: All currency-related fields use `java.math.BigDecimal` with `precision=19` and `scale=2`. This prevents the precision loss inherent in floating-point types like `Double`.
- **Database Schema**:
  - `financial_records`: `id`, `amount` (decimal), `type` (varchar), `category` (varchar), `date` (date), `notes` (text), `user_id` (fk), `created_at` (timestamp), `updated_at` (timestamp).
  - `users`: `id`, `username` (varchar), `password` (varchar), `role` (varchar), `active` (boolean), `created_at`, `updated_at`.

## 4. Security & Access Control
### Roles
| Role | Permissions |
| :--- | :--- |
| **Viewer** | READ records only. |
| **Analyst** | READ records + VIEW dashboard summaries/trends. |
| **Admin** | FULL ACCESS (CRUD on records, dashboard, user management). |

### Authentication Flow
1. **Login**: `POST /api/v1/auth/signin` with credentials.
2. **Token**: Backend returns a JWT (Bearer token).
3. **Authorization**: Client must include the token in the `Authorization: Bearer <token>` header for all subsequent requests.

## 5. API Reference (v1)
Full interactive documentation is available at `/swagger-ui.html` when the application is running.

### Core Endpoints
- `GET /api/v1/records`: List records with pagination and search.
- `POST /api/v1/records`: Create record (Admin).
- `GET /api/v1/dashboard/summary`: Financial aggregates (Analyst/Admin).

## 6. Troubleshooting: Lombok/JDK Issues (TypeTag :: UNKNOWN)
If you encounter `TypeTag :: UNKNOWN` in your IDE:
1. **Lombok Plugin**: Ensure your IDE's **Lombok Plugin** is updated to the latest version.
2. **IntelliJ**: `File -> Settings -> Build, Execution, Deployment -> Compiler -> Annotation Processors -> Enable annotation processing`.
3. **VS Code**: `Java: Clean Java Language Server Workspace`.
4. **Command Line**: Run `mvn clean install` from the terminal to verify the project builds outside the IDE.
