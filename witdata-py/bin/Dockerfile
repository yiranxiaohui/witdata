# 生产阶段（使用更小的基础镜像）
FROM web.yunnet.top:12500/python:3.11-slim

# 安装开发依赖
RUN pip install --no-cache-dir "uvicorn[standard]" gunicorn \
    && pip install --no-cache-dir -r requirements.txt

# 暴露端口
EXPOSE 12800

# 健康检查（带超时设置）
HEALTHCHECK --interval=30s --timeout=10s --start-period=15s --retries=3 \
    CMD curl -f http://localhost:12800/health || exit 1

# 生产环境启动命令
CMD ["gunicorn", "main:app", \
    "--workers", "4", \
    "--worker-class", "uvicorn.workers.UvicornWorker", \
    "--bind", "0.0.0.0:12800", \
    "--timeout", "120"]