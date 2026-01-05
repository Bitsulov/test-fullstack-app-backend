# Копирование зависимостей и кода
FROM maven:3.9.9-eclipse-temurin-17 AS default
WORKDIR /app
COPY pom.xml .
COPY . .

# Дев билд и запуск
FROM default AS dev
EXPOSE 8080
CMD ["./mvnw", "spring-boot:run"]

# Прод билд
FROM default AS build
RUN mvn package -DskipTests

# Прод запуск
FROM eclipse-temurin:17-jre-alpine AS prod
WORKDIR /app
COPY --from=build /app/target/app.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
