FROM web.yunnet.top:12500/openjdk:17
LABEL authors="root"

RUN mkdir -p "/opt/witdata"

COPY witdata.jar /opt/witdata

WORKDIR /opt/witdata

RUN chmod +x /opt/witdata/witdata.jar

CMD ["java", "-jar", "witdata.jar"]