from fastapi import FastAPI
from pydantic import BaseModel, Field
from app.logic import classify_request
app = FastAPI(title="Customer Operations AI Service", version="0.1.0")
class ClassificationRequest(BaseModel):
    subject: str = Field(min_length=1, max_length=180)
    description: str = Field(min_length=1)
@app.get("/health")
def health(): return {"status":"UP","service":"customer-operations-ai"}
@app.post("/api/ai/classify")
def classify(request: ClassificationRequest): return classify_request(request.subject, request.description)
