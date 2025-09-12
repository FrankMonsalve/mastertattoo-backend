# Etapa 1: Build
FROM maven:3.9.11-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos pom y src
COPY pom.xml .
COPY src ./src

# Construimos el JAR sin tests
RUN mvn clean package -DskipTests

# Etapa 2: Runtime
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiamos el JAR generado desde la etapa de build
COPY --from=build /app/target/mastertattoo3-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto de la app
EXPOSE 8080

# Variables de entorno para la base de datos (puedes ajustar según tu proyecto)
ENV SPRING_DATASOURCE_URL=jdbc:mysql://<tu-host>:3306/<tu-base>
ENV SPRING_DATASOURCE_USERNAME=<usuario>
ENV SPRING_DATASOURCE_PASSWORD=<password>

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]
