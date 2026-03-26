FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app
COPY . .
RUN mvn clean package

FROM eclipse-temurin:17-jdk
COPY --from=builder /app/target/vechical-0.0.1.jar /usr/src/vechical-0.0.1.jar

EXPOSE 9898

RUN apt-get update && apt-get install -y curl

CMD ["java","-jar","/usr/src/vechical-0.0.1.jar"]