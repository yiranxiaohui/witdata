FROM web.yunnet.top:12500/openjdk:17
LABEL authors="root"

RUN mkdir "/opt/witdata"

WORKDIR /opt/witdata

COPY ./witdata.jar /opt/witdata

CMD ["java", "-jar", "witdata.jar", "--spring.profiles.active=dev"]