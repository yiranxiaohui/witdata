from pydantic_settings import BaseSettings

class Settings(BaseSettings):
	ONEAPI_BASE_URL: str = "http://59.37.95.157:3000/v1"
	ONEAPI_API_KEY: str = "sk-FoCnPgfRKIiOpyJLB375730cCc2448CdAa12C394C7EdAf0e"
	OPENAPI_BASE_URL: str = "http://114.132.83.76:1699"
	REQUEST_TIMEOUT: int = 30
	CORS_ORIGINS: list = ["*"]
	LOG_LEVEL: str = "info"


settings = Settings()
