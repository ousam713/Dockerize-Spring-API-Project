# Stage 1: Build the application
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests


# Stage 2: Create the final image
FROM eclipse-temurin:21-jre
WORKDIR /app
# Copy the built jar file from the builder stage
COPY --from=builder /app/target/library-0.0.1-SNAPSHOT.jar ./library-app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "library-app.jar"]