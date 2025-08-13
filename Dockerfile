# 1. Use a lightweight JDK base image
FROM eclipse-temurin:21-jdk AS build

# 2. Copy application jar
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

# 3. Run the jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
