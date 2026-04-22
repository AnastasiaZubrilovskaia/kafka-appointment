FROM maven:3.9.12-eclipse-temurin-21 AS build
WORKDIR /service
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /service
COPY --from=build /service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]