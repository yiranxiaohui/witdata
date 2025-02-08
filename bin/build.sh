git pull
mvn package
docker build -t web.yunnet.top:12500/witdata ./bin
docker push web.yunnet.top:12500/witdata:latest