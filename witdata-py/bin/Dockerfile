# 生产阶段（使用更小的基础镜像）
FROM web.yunnet.top:12500/python:3.11-slim

COPY . .

# 配置镜像源
RUN sed -i 's/deb.debian.org/mirrors.tuna.tsinghua.edu.cn/g' /etc/apt/sources.list \
    && sed -i 's/security.debian.org/mirrors.tuna.tsinghua.edu.cn/g' /etc/apt/sources.list

# 配置 PyPI 镜像
ENV PIP_INDEX_URL=https://pypi.tuna.tsinghua.edu.cn/simple
ENV PIP_TRUSTED_HOST=pypi.tuna.tsinghua.edu.cn

# 安装开发依赖
COPY requirements.txt .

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