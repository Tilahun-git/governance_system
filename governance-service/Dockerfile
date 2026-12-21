# syntax=docker/dockerfile:1.7

# ============================================================
# Stage 1: Build
# ============================================================
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy POM first — cached unless pom.xml changes
COPY pom.xml .

# Copy Maven settings (fast mirror) — cached unless settings.xml changes
COPY settings.xml /root/.m2/settings.xml

# Download all dependencies into a BuildKit cache mount.
# This persists across builds and is NOT stored in image layers.
RUN --mount=type=cache,target=/root/.m2 \
    mvn dependency:go-offline -B

# Copy source — changes here only trigger compile, NOT re-download
COPY src ./src

# Compile + package using cached dependencies
RUN --mount=type=cache,target=/root/.m2 \
    mvn package -Dmaven.test.skip=true -T 1C -B

# ============================================================
# Stage 2: Runtime
# ============================================================
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]