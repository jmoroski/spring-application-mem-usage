FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy the built JAR file
COPY target/baseline-*.jar app.jar

# Expose port
EXPOSE 8083

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]