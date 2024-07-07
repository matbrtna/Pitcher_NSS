FROM openjdk:11

WORKDIR app

COPY target/sem-0.0.1.jar /app/application.jar

EXPOSE 8081

CMD ["java", "-jar", "application.jar"]
