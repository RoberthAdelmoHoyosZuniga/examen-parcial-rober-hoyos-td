# Build stage
FROM eclipse-temurin:21-jdk-jammy as builder
WORKDIR /app

# Copy gradle files
COPY gradle gradle
COPY gradlew gradlew
COPY build.gradle build.gradle
COPY settings.gradle settings.gradle

# Copy source code
COPY src src

# Build the application
RUN chmod +x gradlew && ./gradlew clean build -x test

# Runtime stage
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Copy the built jar from builder
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose port
EXPOSE 85

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
