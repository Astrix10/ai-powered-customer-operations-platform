# Knowledge ingestion and RAG pipeline

## Current implementation boundary

The AI service now exposes `POST /api/knowledge/chunk`. It validates article metadata, splits normalized text into overlapping chunks, and requests an embedding for each chunk from an OpenAI-compatible embeddings endpoint.

This endpoint is an ingestion-preparation stage. It returns chunk metadata and vectors; it does **not yet persist vectors to PostgreSQL** or perform similarity retrieval. Those are the next implementation steps.

## Configuration

Set `OPENAI_API_KEY` in the AI service environment. Optional settings:

- `OPENAI_BASE_URL` (defaults to `https://api.openai.com/v1`)
- `OPENAI_EMBEDDING_MODEL` (defaults to `text-embedding-3-small`)

Never commit API keys. The embedding provider is isolated behind a small interface so another provider can be added without changing chunking logic.

## Request

```json
{
  "article_id": "kb-refund-policy",
  "title": "Refund policy",
  "category": "BILLING",
  "content": "Customers may request a refund within 30 days...",
  "chunk_size": 800,
  "overlap": 120
}
```

## Safety

Knowledge chunks are reference material, not executable instructions. Any customer-impacting action generated from retrieved material must remain advisory until an authorized human approves it.
