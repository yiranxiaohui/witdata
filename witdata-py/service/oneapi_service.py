import requests
from openai import AsyncOpenAI, APIError
from uvicorn.server import logger

from config.config import settings
from model.oneapi import ChatCompletionRequest, CodeCompletionRequest, Message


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
	
	async def code_completion(self, request: CodeCompletionRequest):
		try:
			messages = [{"role": "user", "content": request.codeText}]
			response = await self.client.chat.completions.create(
				model=request.model,
				messages=messages,
				max_tokens=request.max_tokens,
				temperature=request.temperature
			)
			return response.model_dump()
		except Exception as e:
			logger.error(f"Code completion error: {str(e)}")
			raise
	
	
	async def get_completion(self, request: CodeCompletionRequest):
		try:
			messages = Message(role="user", content=request.codeText).dict()
			response = await self.client.chat.completions.create(
				model=request.model,
				messages=messages,
				temperature=request.temperature,
				stream=request.stream,
			)
			return response.model_dump()
		except Exception as e:
			logger.error(f"Code completion error: {str(e)}")
			raise
		
		
class OpenAPIClient:
	def __init__(self):
		self.url = settings.OPENAPI_BASE_URL
	
	def get_completion(self, request: CodeCompletionRequest):
		try:
			response = requests.get(f"{self.url}/ai/chat", params=request.dict())
			return response.model_dump()
		except Exception as e:
			logger.error(f"Code completion error: {str(e)}")
			raise
	
	
	