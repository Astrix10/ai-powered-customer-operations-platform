# API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/tickets` | List tickets; optional `status` and `search` query parameters |
| POST | `/api/tickets` | Create a ticket |
| GET | `/api/tickets/{id}` | Read a ticket |
| PATCH | `/api/tickets/{id}/status` | Update status using JSON: `{"status":"IN_PROGRESS"}` |
| GET | `/actuator/health` | Service health |

Ticket status values: `OPEN`, `IN_PROGRESS`, `WAITING_FOR_CUSTOMER`, `RESOLVED`, `CLOSED`.

AI service at `http://localhost:8000`: `GET /health`, `POST /api/ai/classify`.
