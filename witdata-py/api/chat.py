import logging

from fastapi import APIRouter, Depends, HTTPException
from openai import APIError
from starlette.responses import StreamingResponse

from model.oneapi import ChatCompletionRequest, ChatCompletionResponse, CodeCompletionRequest, code_completion_prompt, \
	code_completion_prompt_lang, CodeCompletionResponse, Suggestion, Suggestions, ChatCompletion
from model.status import Status
from service.oneapi_service import OneAPIClient

router = APIRouter(tags=["OneAPI"])
logger = logging.getLogger(__name__)

@router.post("/solve",status_code=Status.SUCCESS, response_model=ChatCompletionResponse)
async def chat_completions(
		request: ChatCompletionRequest,
		client: OneAPIClient = Depends()
):
	try:
		openai_response = await client.chat_completion(request)
		return ChatCompletionResponse(data=ChatCompletion(**openai_response))
	except APIError as e:
		raise HTTPException(status_code=e.status_code, detail=e.message)
	except Exception as e:
		raise HTTPException(status_code=Status.SERVICE_UNAVAILABLE, detail=str(e))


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


@router.post("/codeComplete")
async def ai_complete(
		request: CodeCompletionRequest,
		client: OneAPIClient = Depends()
):
	try:
		request.codeText = code_completion_prompt_lang(request.codeText, request.language)
		response = await client.code_completion(request)
		# 解析响应
		response = ChatCompletionResponse(**response)
		codeSuggestions = response.choices[0]['message']['content'].split('\n\n')
		codeSuggestions = [sug.replace("\n", "").replace("\r", "") for sug in codeSuggestions if sug.strip()]
		suggestions = Suggestions(suggestions=[Suggestion(label=f"AI建议{i+1}",code=sug,description=sug[:10]+'...') for i,sug in enumerate(codeSuggestions)])
		return CodeCompletionResponse(data=suggestions)
	
	except Exception as e:
		raise HTTPException(
			status_code=Status.SERVICE_UNAVAILABLE,
			detail=f"OpenAI Service Error: {str(e)}"
		)