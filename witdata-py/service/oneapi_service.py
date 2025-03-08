from openai import AsyncOpenAI, APIError
from uvicorn.server import logger

from config.config import settings
from model.oneapi import ChatCompletionRequest


class OneAPIClient:
    def __init__(self):
        self.client = AsyncOpenAI(
            base_url=settings.ONEAPI_BASE_URL,
            api_key=settings.ONEAPI_API_KEY,
            timeout=settings.REQUEST_TIMEOUT
        )

    async def chat_completion(self, request: ChatCompletionRequest):
        try:
            response = await self.client.chat.completions.create(
                model=request.model,
                messages=[m.dict() for m in request.messages],
                temperature=request.temperature,
                max_tokens=request.max_tokens,
                stream=request.stream
            )
            return response.model_dump()
        except APIError as e:
            logger.error(f"OneAPI request failed: {e.message}")
            raise
        except Exception as e:
            logger.error(f"Unexpected error: {str(e)}")
            raise

    async def stream_chat(self, request: ChatCompletionRequest):
        try:
            # 直接返回异步生成器，不要用yield
            stream = await self.client.chat.completions.create(
                model=request.model,
                messages=[m.dict() for m in request.messages],
                temperature=request.temperature,
                max_tokens=request.max_tokens,
                stream=True
            )
            async for chunk in stream:  # 正确使用异步迭代
                yield chunk
        except Exception as e:
            logger.error(f"Streaming error: {str(e)}")
            raise