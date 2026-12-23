from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from app.logic import classify_request
from app.knowledge import chunk_text, OpenAIEmbeddingProvider

app = FastAPI(title="Customer Operations AI Service", version="0.2.0")


class ClassificationRequest(BaseModel):
    subject: str = Field(min_length=1, max_length=180)
    description: str = Field(min_length=1)


class KnowledgeIngestRequest(BaseModel):
    article_id: str = Field(min_length=1, max_length=100)
    title: str = Field(min_length=1, max_length=250)
    content: str = Field(min_length=1)
    category: str | None = Field(default=None, max_length=80)
    chunk_size: int = Field(default=800, ge=100, le=4000)
    overlap: int = Field(default=120, ge=0, le=1000)


@app.get("/health")
def health():
    return {"status": "UP", "service": "customer-operations-ai"}


@app.post("/api/ai/classify")
def classify(request: ClassificationRequest):
    return classify_request(request.subject, request.description)


@app.post("/api/knowledge/chunk")
def chunk_knowledge(request: KnowledgeIngestRequest):
    """Prepare article chunks and embeddings for persistence by the knowledge store."""
    try:
        chunks = chunk_text(request.content, request.chunk_size, request.overlap)
        embedder = OpenAIEmbeddingProvider()
        return {
            "articleId": request.article_id,
            "title": request.title,
            "category": request.category,
            "model": embedder.model,
            "chunks": [
                {"chunkIndex": chunk.index, "content": chunk.text, "embedding": embedder.embed(chunk.text)}
                for chunk in chunks
            ],
        }
    except ValueError as exception:
        raise HTTPException(status_code=422, detail=str(exception)) from exception
    except RuntimeError as exception:
        raise HTTPException(status_code=503, detail=str(exception)) from exception
    except Exception as exception:
        raise HTTPException(status_code=502, detail="Embedding provider request failed") from exception
