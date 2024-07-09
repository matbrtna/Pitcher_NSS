FROM openjdk:17

WORKDIR /app

COPY target/*.jar sem.jar

EXPOSE 8081

CMD ["java", "-jar", "sem.jar"]
