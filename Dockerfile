# ---- Build stage: compila y empaqueta el jar con Maven y JDK 21 ----
FROM maven:3.10.3-eclipse-temurin-21 AS build
WORKDIR /app

# Primero las dependencias para aprovechar la caché de capas de Docker
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw mvnw.cmd ./
RUN ./mvnw -B dependency:go-offline

COPY src src
RUN ./mvnw -B clean package -DskipTests

# ---- Runtime stage: JRE ligero ----
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=build /app/target/backend-0.0.1-SNAPSHOT.jar app.jar

# Render inyecta PORT al contenedor; application.yml lo usa con fallback a 8080.
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
