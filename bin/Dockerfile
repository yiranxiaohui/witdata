FROM web.yunnet.top:12500/maven:3.9.9-amazoncorretto-17-debian as build
LABEL authors="root"

RUN mkdir -p "/opt/witdata"

WORKDIR /opt/witdata

COPY ../../witdata /opt/

RUN mvn clean package -DskipTests

#RUN chmod +x /opt/witdata/witdata.jar

CMD ["java", "-jar", "bin/witdata.jar"]

#FROM web.yunnet.top:12500/openjdk:17
#
#WORKDIR