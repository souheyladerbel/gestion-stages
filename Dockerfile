# ---- Etape 1 : compilation avec Maven ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
# copier le pom puis telecharger les dependances (cache)
COPY pom.xml .
RUN mvn -q dependency:go-offline
# copier le code source et construire le jar
COPY src ./src
RUN mvn -q -DskipTests clean package

# ---- Etape 2 : image d'execution (plus legere) ----
FROM eclipse-temurin:17-jre
WORKDIR /app
# recuperer le jar construit a l'etape precedente
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
