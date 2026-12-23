"""Knowledge article chunking and embedding primitives for the RAG pipeline."""
from __future__ import annotations

from dataclasses import dataclass
from typing import Protocol
import os
import httpx


@dataclass(frozen=True)
class KnowledgeChunk:
    """A text segment with stable source metadata."""
    index: int
    text: str


def chunk_text(text: str, chunk_size: int = 800, overlap: int = 120) -> list[KnowledgeChunk]:
    """Split text into bounded, overlapping chunks without dropping source content."""
    if not text or not text.strip():
        raise ValueError("Knowledge article content must not be empty")
    if chunk_size < 1 or overlap < 0 or overlap >= chunk_size:
        raise ValueError("Require chunk_size > overlap >= 0")
    normalized = " ".join(text.split())
    chunks: list[KnowledgeChunk] = []
    start = 0
    while start < len(normalized):
        end = min(start + chunk_size, len(normalized))
        if end < len(normalized):
            boundary = normalized.rfind(" ", start, end)
            if boundary > start:
                end = boundary
        chunks.append(KnowledgeChunk(index=len(chunks), text=normalized[start:end]))
        if end == len(normalized):
            break
        start = end - overlap
    return chunks


class EmbeddingProvider(Protocol):
    """Contract implemented by configured embedding providers."""
    def embed(self, text: str) -> list[float]: ...


class OpenAIEmbeddingProvider:
    """Creates embeddings through an OpenAI-compatible embeddings endpoint."""

    def __init__(self, api_key: str | None = None, model: str | None = None,
                 base_url: str | None = None) -> None:
        self.api_key = api_key or os.getenv("OPENAI_API_KEY")
        self.model = model or os.getenv("OPENAI_EMBEDDING_MODEL", "text-embedding-3-small")
        self.base_url = (base_url or os.getenv("OPENAI_BASE_URL", "https://api.openai.com/v1")).rstrip("/")
        if not self.api_key:
            raise RuntimeError("OPENAI_API_KEY is required for embedding generation")

    def embed(self, text: str) -> list[float]:
        """Return the provider vector; propagate provider errors to the API layer."""
        response = httpx.post(
            f"{self.base_url}/embeddings",
            headers={"Authorization": f"Bearer {self.api_key}"},
            json={"model": self.model, "input": text},
            timeout=30.0,
        )
        response.raise_for_status()
        return response.json()["data"][0]["embedding"]
