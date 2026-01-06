# Estágio 1: Build (Opcional se você já tiver o .jar, mas vamos automatizar)
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
# ... (partes anteriores do arquivo)
COPY . .
RUN mvn clean package -DskipTests -Dproject.build.sourceEncoding=UTF-8
# ... (restante do arquivo)

# Estágio 2: Runtime
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
# Copia o jar gerado no estágio anterior
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]