FROM eclipse-temurin:17-jdk-alpine

WORKDIR /configapp

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} configapp.jar

EXPOSE 9621

ENTRYPOINT ["java","-jar","configapp.jar"]
