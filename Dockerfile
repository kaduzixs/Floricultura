# Build stage: compila a aplicação com Maven e Java 21
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B -DskipTests clean package

# Runtime stage: imagem menor, somente com Java 21
FROM eclipse-temurin:21-jre
WORKDIR /app

ENV JAVA_OPTS=""
ENV PORT=8080

COPY --from=build /app/target/*.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Dserver.address=0.0.0.0 -Dserver.port=${PORT:-8080} -jar /app/app.jar"]
