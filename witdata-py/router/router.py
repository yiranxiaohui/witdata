from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from api.chat import router as chat_router
from model import status

app = FastAPI()

# 配置CORS
origins = [
    "*",
]

app.add_middleware(
    CORSMiddleware,
    allow_origins=origins,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

app.include_router(chat_router, prefix="/oneapi/chat", tags=["Chat"])

# 健康检查
@app.get("/health", tags=["Health"], status_code=status.Status.SUCCESS,)
async def health_check():
    return {"status": "healthy"}