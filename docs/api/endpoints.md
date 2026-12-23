# API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/tickets?page=0&size=20&sortBy=createdAt&direction=DESC` | Paginated ticket list |
| GET | `/api/tickets?status=OPEN&search=refund` | Filter by status and subject |
| POST | `/api/tickets` | Create a ticket; triggers best-effort AI classification |
| GET | `/api/tickets/{id}` | Read a ticket |
| PATCH | `/api/tickets/{id}/status` | Update status with JSON `{"status":"IN_PROGRESS"}` |
| GET | `/api/tickets/{id}/audit` | Chronological audit events |
| GET | `/actuator/health` | Service health |

Supported statuses: `OPEN`, `IN_PROGRESS`, `WAITING_FOR_CUSTOMER`, `RESOLVED`, `CLOSED`.

Collection responses include `content`, `page`, `size`, `totalElements`, `totalPages`, `first` and `last`.
Invalid requests return a consistent error object with timestamp, status, message, path and field validation errors.

AI service at `http://localhost:8000`: `GET /health`, `POST /api/ai/classify`.
