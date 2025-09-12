# Etapa 1: construir el JAR
FROM maven:3.9.11-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos pom y src
COPY pom.xml .
COPY src ./src

# Construimos el JAR
RUN mvn clean package -DskipTests

# Etapa 2: ejecutar la app
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiamos el JAR generado
COPY --from=build /app/target/*.jar app.jar

# Exponemos puerto de Spring Boot
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]
