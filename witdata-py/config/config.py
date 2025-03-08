from pydantic_settings import BaseSettings

class Settings(BaseSettings):
	ONEAPI_BASE_URL: str = "http://59.37.95.157:3000/v1"
	ONEAPI_API_KEY: str = "sk-FoCnPgfRKIiOpyJLB375730cCc2448CdAa12C394C7EdAf0e"
	REQUEST_TIMEOUT: int = 30
	CORS_ORIGINS: list = ["*"]
	LOG_LEVEL: str = "info"
	
	class Config:
		env_file = ".env"


settings = Settings()
