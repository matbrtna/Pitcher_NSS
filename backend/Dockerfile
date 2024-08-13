FROM openjdk:17-jdk

WORKDIR /app

COPY target/*.jar application.jar

EXPOSE 8081

ENV JAVA_HOME=/usr/java/openjdk-17/
ENV PATH=$JAVA_HOME/bin:$PATH
ENV JAVA_VERSION=17.0.2

CMD ["java", "-jar", "application.jar"]
