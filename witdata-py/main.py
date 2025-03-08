from router.router import app
import uvicorn

if __name__ == "__main__":
    uvicorn.run(app,
                host="127.0.0.1",
                port=12800,
                log_config="./config/uvicorn_config.json")