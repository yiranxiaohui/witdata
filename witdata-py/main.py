from fastapi import FastAPI, HTTPException
from similarity import sql_similarity
import uvicorn
from pydantic import BaseModel
# 创建FastAPI应用
app = FastAPI(
    title="SQL相似度API",
    description="计算两个SQL语句的重复度",
    version="1.0.0"
)

# 定义请求模型
class SQLCompareRequest(BaseModel):
    sql1: str
    sql2: str

# 定义响应模型
class SQLSimilarityResponse(BaseModel):
    similarity: float
    sql1: str
    sql2: str

@app.post("/compare-sql", response_model=SQLSimilarityResponse)
async def compare_sql(request: SQLCompareRequest):
    """计算两个SQL语句的重复度
    
    Args:
        request: 包含两个SQL语句的请求
        
    Returns:
        包含重复度(相似度)的响应
    """
    try:
        # 计算相似度
        similarity = sql_similarity(request.sql1, request.sql2)
        
        # 返回结果
        return SQLSimilarityResponse(
            similarity=similarity,
            sql1=request.sql1,
            sql2=request.sql2
        )
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"计算相似度时出错: {str(e)}")

# 添加根路径响应
@app.get("/")
async def root():
    return {"message": "SQL相似度API服务正在运行，请使用 /compare-sql 接口"}

# 启动服务器的代码
if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=8000)