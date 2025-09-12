# Etapa 1: Construir la aplicación
FROM maven:3.9.3-eclipse-temurin-17 AS build

WORKDIR /app

# Copiar pom.xml y descargar dependencias primero (caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar el resto del proyecto
COPY src ./src

# Generar el JAR
RUN mvn clean package -DskipTests

# Etapa 2: Ejecutar la aplicación
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiar el JAR generado
COPY --from=build /app/target/*.jar app.jar

# Exponer el puerto que usa tu backend
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]
