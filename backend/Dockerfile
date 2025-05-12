FROM maven:latest AS builder
WORKDIR /backend
COPY ./pom.xml .
RUN mvn verify clean --fail-never
COPY ./src ./src/
RUN mvn clean package -DskipTests -Dspring.profiles.active=docker

FROM eclipse-temurin:21
WORKDIR /backend
RUN apt-get update && apt-get install -y netcat-openbsd
COPY --from=builder /backend/target .
EXPOSE 8080
CMD ["java", "-jar", "backend-0.0.1-SNAPSHOT.jar"]
