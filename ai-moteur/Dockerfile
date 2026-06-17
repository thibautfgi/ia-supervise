# --- Etape 1 : build avec Maven + JDK 21 ---
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Cache des dependances : on copie d'abord le pom
COPY pom.xml ./
RUN mvn -q dependency:go-offline

# Build de l'application
COPY src ./src
RUN mvn -q clean package -DskipTests

# --- Etape 2 : image d'execution legere (JRE 21) ---
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/ai-moteur.jar app.jar

# Render injecte la variable PORT
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
