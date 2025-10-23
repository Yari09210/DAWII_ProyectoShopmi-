FROM ubuntu:latest
LABEL authors="Angie"
WORKDIR /app
# Cambia el nombre del jar si es necesario
COPY target/*.jar app.jar
EXPOSE ${SERVER_PORT:-8083}
ENTRYPOINT ["java","-jar","/app/app.jar"]
