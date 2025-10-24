# Build stage
FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre
LABEL authors="Angie"
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE ${SERVER_PORT:-8083}
ENTRYPOINT ["java","-jar","/app/app.jar"]
