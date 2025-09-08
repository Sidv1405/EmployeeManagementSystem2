# --- STAGE 1: Build aplication with Maven ---
# Principle 1: Use a specific, lean image for building
FROM maven:3.9-eclipse-temurin-21-alpine AS builder

# Set the working directory
WORKDIR /app

# Principle 3: Optimize layer caching
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy the source code and build the application
COPY src ./src
RUN mvn clean package -DskipTests

# --- STAGE 2: Run the application in a minimal environment ---
# Principle 1 & 2: Use a minimal JRE image for the final stage
FROM eclipse-temurin:21-jre-alpine

# Set the working directory
WORKDIR /app

# Principle 4: Create a non-root user for security
# Create a dedicated group and user to run the application
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Switch to the non-root user
USER appuser

# Copy the built JAR file from the 'builder' stage
# Using a wildcard (*) is more robust than a hardcoded version number
COPY --from=builder /app/target/*.jar app.jar

# Expose the port the application runs on
EXPOSE 8080

# The command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]