# API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/tickets` | List tickets |
| POST | `/api/tickets` | Create a ticket |
| GET | `/api/tickets/{id}` | Read a ticket |
| PATCH | `/api/tickets/{id}/status?status=IN_PROGRESS` | Update status |

AI service at `http://localhost:8000`: `GET /health`, `POST /api/ai/classify`.
