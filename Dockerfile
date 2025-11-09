# Stage 1: Build Angular app
FROM node:18 AS frontend

WORKDIR /app/ui

COPY ui/package*.json ./
RUN npm install
COPY ui/ ./
RUN npm run build --prod

# Stage 2: Build Spring Boot backend
FROM maven:3.8.5-openjdk-17 AS backend

WORKDIR /app

COPY . .
RUN mvn clean install -DskipTests

# Stage 3: Final image with full app
FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy Spring Boot JAR (Angular already built into resources/static by previous stage)
COPY --from=backend /app/target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]
