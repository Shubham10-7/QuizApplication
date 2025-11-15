# Start from an official OpenJDK image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy the built jar into the container
COPY target/QuizProj-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app runs on
EXPOSE 8080

# Use environment variables for DB credentials
# These can be overridden by Render dashboard settings
ENV DB_URL=jdbc:postgresql://localhost:5432/testdb
ENV DB_USERNAME=postgres
ENV DB_PASSWORD=password

# Command to run the jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
