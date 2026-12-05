FROM amazoncorretto:21

WORKDIR /app

COPY java-1.0-SNAPSHOT.jar signal.jar

ENTRYPOINT ["java", "-jar", "/app/signal.jar"]