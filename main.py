from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from typing import Literal

app = FastAPI(title="Умный API", version="0.1.0")

class SolveRequest(BaseModel):
    grade: str = Field(min_length=1, max_length=40)
    subject: str = Field(min_length=1, max_length=80)
    task: str = Field(min_length=1, max_length=12000)
    explanation_level: Literal["child", "parent", "full"] = "full"

class SolveResponse(BaseModel):
    status: str
    message: str
    solution: dict | None = None

@app.get("/health")
def health():
    return {"status": "ok", "service": "umny-api"}

@app.post("/v1/solve", response_model=SolveResponse)
def solve(req: SolveRequest):
    # TODO: подключить AI-провайдера на сервере.
    # Не помещайте API-ключ в Android-приложение.
    raise HTTPException(
        status_code=501,
        detail="AI-провайдер ещё не подключён. Добавьте серверный адаптер и безопасное хранение ключа."
    )
