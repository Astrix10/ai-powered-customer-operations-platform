# System Overview

- React + TypeScript provides the agent workspace.
- Spring Boot owns ticket lifecycle, validation and persistence.
- FastAPI provides request classification and recommended actions.
- PostgreSQL with pgvector stores operational data and supports future semantic retrieval.

## Workflow
1. Submit a customer request.
2. Validate and persist the ticket.
3. Classify category, priority and sentiment.
4. Retrieve relevant knowledge and suggest next actions (retrieval integration is a next increment).
5. Require human approval before sensitive actions or customer-facing execution.

AI output is advisory and must never independently issue refunds, change accounts, cancel subscriptions or send customer communications.
