# Finance Data Processing Backend (Premium v2)

A professional-grade finance management system built with **Java Spring Boot**, emphasizing core backend principles: API design, financial precision, layered architecture, and granular access control.

## 🚀 Key Improvements in v2
- **Financial Precision**: All monetary values use `BigDecimal` to prevent floating-point errors.
- **DTO Pattern**: Separation of concerns between API and Persistence layers.
- **Advanced API**: Added support for **Pagination**, **Sorting**, and **Keyword Search**.
- **Interactive documentation**: Integrated **Swagger/OpenAPI**.
- **Audit Logging**: Automatic tracking of `createdAt` and `updatedAt` for all records and users.

### Run the Application
1. Clone the repository and navigate to the project root.
2. Build the project: `mvn clean install`
3. Run the application: `mvn spring-boot:run`
4. The API will be available at `http://localhost:5000`.
5. **Swagger UI**: Access documentation at `http://localhost:5000/swagger-ui.html`.

## 🔐 Authentication & Access Control
The system uses **JWT (JSON Web Tokens)** for stateless authentication. Roles are enforced at the method level using `@PreAuthorize`.

### Default Credentials (Auto-seeded)
| Role | Username | Password | Permissions |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin` | `admin123` | Full CRUD on Records & Users, Dashboard Analytics |
| **Analyst** | `analyst` | `analyst123` | Read Records, Dashboard Trends & Summaries |
| **Viewer** | `viewer` | `viewer123` | Read-only access to Records |

## 📊 API Endpoints (v1)

### Authentication
- `POST /api/v1/auth/signin`: Authenticate and receive a JWT.

### Financial Records
- `GET /api/v1/records`: List and filter records. 
  - Parameters: `type`, `category`, `startDate`, `endDate`, `keyword`, `page`, `size`, `sort`.
- `POST /api/v1/records`: Create a new record (**Admin only**).
- `PUT /api/v1/records/{id}`: Update a record (**Admin only**).
- `DELETE /api/v1/records/{id}`: Delete a record (**Admin only**).

### Dashboard & Analytics (Admin/Analyst)
- `GET /api/v1/dashboard/summary`: Net balance, total income, and total expenses.
- `GET /api/v1/dashboard/categories`: Breakdown of spending by category.
- `GET /api/v1/dashboard/recent`: Last 10 financial activities.
- `GET /api/v1/dashboard/trends`: Monthly income vs. expense trends.

### User Management (Admin only)
- `GET /api/v1/users`: List all users.
- `PUT /api/v1/users/{id}/status`: Enable/Disable user (**Admin only**).
- `DELETE /api/v1/users/{id}`: Delete a user (**Admin only**).

## 🛠️ Architecture & Design Decisions
- **Framework**: Spring Boot 3, Spring Security, Data JPA.
- **Precision**: `BigDecimal` (precision=19, scale=2) for all financial amounts.
- **DTOs**: Manual mapping via `FinanceMapper` to ensure controlled data exposure.
- **Validation**: Strict JSR-303 validation on all request DTOs.
- **Error Handling**: Standardized JSON error response structure via `GlobalExceptionHandler`.
