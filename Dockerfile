FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY . .

RUN mvn clean package -DskipTests


FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# cria diretórios de importação
RUN mkdir -p /app/imports/concluido \
             /app/imports/processar \
             /app/imports/erro

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]