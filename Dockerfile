# ---------- Etapa 1: compilar el proyecto con Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copiamos primero el pom.xml y descargamos dependencias (aprovecha caché de Docker)
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copiamos el resto del código y compilamos el .jar (sin correr los tests)
COPY src ./src
RUN mvn -B clean package -DskipTests

# ---------- Etapa 2: imagen final, solo con el JRE (más liviana) ----------
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Render asigna el puerto real vía la variable de entorno PORT
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
