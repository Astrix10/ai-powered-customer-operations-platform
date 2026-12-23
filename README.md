# AI-Powered Customer Operations Platform

An enterprise-style customer operations workspace for managing customers and support tickets with AI-assisted triage, knowledge retrieval, recommended actions, and human approval.

## Architecture

- **Frontend:** React, TypeScript, Vite, React Router, TanStack Query
- **Core API:** Java 21, Spring Boot 3, Spring Security, Spring Data JPA
- **AI service:** Python 3.11+, FastAPI, pluggable LLM adapter, retrieval pipeline
- **Data:** PostgreSQL with pgvector-compatible schema
- **Local development:** Docker Compose

## Core workflows

1. Create and manage customers and support tickets.
2. Classify a ticket, estimate priority and sentiment, and explain the result.
3. Retrieve relevant knowledge-base articles for a ticket.
4. Generate suggested next actions.
5. Require a human decision before sensitive actions are executed.
6. Record ticket activity and approval decisions for auditability.

## Repository layout

```text
frontend/       React + TypeScript application
backend/        Spring Boot REST API and persistence
ai-service/     FastAPI AI orchestration and retrieval service
infrastructure/ PostgreSQL and local infrastructure
docs/           Requirements, architecture, and API notes
```

## Quick start

Prerequisites: Docker Desktop, Java 21+, Node.js 20+, and Python 3.11+.

1. Copy `.env.example` to `.env` and adjust values as needed.
2. Start PostgreSQL:

   ```bash
   docker compose up -d postgres
   ```

3. Start the backend:

   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```

   On Windows PowerShell use `.`mvnw.cmd spring-boot:run`.

4. Start the AI service:

   ```bash
   cd ai-service
   python -m venv .venv
   # Activate the environment, then:
   pip install -r requirements.txt
   uvicorn app.main:app --reload --port 8001
   ```

5. Start the frontend:

   ```bash
   cd frontend
   npm install
   npm run dev
   ```

The API is served at `http://localhost:8080`, the AI service at `http://localhost:8001`, and the frontend at `http://localhost:5173`.

## Configuration

The application has safe development defaults. Configure database credentials, service URLs, and any LLM provider key using environment variables. Never commit secrets. Without an LLM key the AI service uses a deterministic local fallback so core workflows remain demoable.

## Development status

This repository starts with a working foundation and a first vertical slice. Treat AI output as a recommendation, not an authority: sensitive actions are represented as approval requests and are not executed automatically.

## License

MIT
