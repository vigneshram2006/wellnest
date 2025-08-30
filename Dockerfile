FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/wellnest-1.0.0.jar wellnest.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","wellnest.jar"]
