
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM ghcr.io/eclipse-ee4j/glassfish:7.0.16

COPY --from=build /app/target/VelvetStreet-1.0-SNAPSHOT.war /opt/glassfish7/glassfish/domains/domain1/autodeploy/ROOT.war
