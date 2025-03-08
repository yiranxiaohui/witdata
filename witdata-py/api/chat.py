from fastapi import APIRouter, Depends, HTTPException
from openai import APIError
from starlette.responses import StreamingResponse

from model.oneapi import ChatCompletionRequest, ChatCompletionResponse
from service.oneapi_service import OneAPIClient

router = APIRouter(tags=["OneAPI"])

@router.post("/oneapi")
async def chat_completions(
		request: ChatCompletionRequest,
		client: OneAPIClient = Depends()
):
	try:
		openai_response = await client.chat_completion(request)
		
		return ChatCompletionResponse(**openai_response)
	except APIError as e:
		raise HTTPException(status_code=e.status_code, detail=e.message)
	except Exception as e:
		raise HTTPException(status_code=503, detail=str(e))
	
@router.post("/stream")
async def chat_completions_stream(
		request: ChatCompletionRequest,
		client: OneAPIClient = Depends()
):
	async def generate():
		try:
			async for chunk in client.stream_chat(request):
				yield f"data: {chunk.model_dump_json()}\n\n"
		except Exception as e:
			yield f"data: [ERROR] {str(e)}\n\n"
		finally:
			yield "data: [DONE]\n\n"
	
	return StreamingResponse(
		generate(),
		media_type="text/event-stream"
	)
	
