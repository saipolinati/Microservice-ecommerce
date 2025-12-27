FROM eclipse-temurin:17-jdk-alpine

WORKDIR /cloudGateWay

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} cloudGateWay.jar

EXPOSE 9090

ENTRYPOINT ["java","-jar","cloudGateWay.jar"]
