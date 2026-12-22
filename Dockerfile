FROM openjdk:22-jdk
WORKDIR /app
COPY target/Studentapp.jar .
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "Studentapp.jar"]
