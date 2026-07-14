# ---- Etapa 1: compilar con Maven ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
# Descarga las dependencias primero (aprovecha cache de Docker si el pom no cambia)
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

# ---- Etapa 2: imagen final, liviana, solo con el JRE ----
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/target/bodega-manto.war app.war

# Render inyecta la variable PORT automáticamente; application.properties ya la lee
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.war"]
