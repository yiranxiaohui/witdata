git pull
# 构建镜像（使用缓存）
docker build -t web.yunnet.top:12500/witdata-py ./witdata-py/bin/
docker push web.yunnet.top:12500/witdata-py:latest