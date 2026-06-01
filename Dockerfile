# ビルド環境
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN chmod +x ./mvnw && ./mvnw clean package -DskipTests

# 実行環境
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=build /app/target/omikuji-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]