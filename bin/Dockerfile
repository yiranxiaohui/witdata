FROM web.yunnet.top:12500/maven:3.9.9-amazoncorretto-17-debian
LABEL authors="root"

RUN mkdir -p "/opt/witdata"

WORKDIR /opt/witdata

RUN chmod +x /opt/witdata/witdata.jar

CMD ["java", "-jar", "witdata.jar"]