# Build one selected service and its reactor dependencies.
# Example: docker build --build-arg SERVICE_MODULE=cart/cart --build-arg SERVICE_ARTIFACT=cart -t pomato-cart .
FROM maven:3.9.11-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY . .
ARG SERVICE_MODULE=userservice/userservice
ARG SERVICE_ARTIFACT=userservice
RUN mvn -B -f pom.xml -pl "${SERVICE_MODULE}" -am -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
ARG SERVICE_MODULE=userservice/userservice
ARG SERVICE_ARTIFACT=userservice
COPY --from=build /workspace/${SERVICE_MODULE}/target/${SERVICE_ARTIFACT}-0.0.1-SNAPSHOT.jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]