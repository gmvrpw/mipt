FROM gradle:7.6.1-jdk17 AS builder
COPY . /2-rabbitmq-manager
WORKDIR /2-rabbitmq-manager
RUN gradle build --no-daemon

FROM openjdk:17
COPY --from=builder /2-rabbitmq-manager/build/libs/*.jar /manager/2-rabbitmq-manager.jar
WORKDIR /manager/
ENTRYPOINT ["java", "-jar", "2-rabbitmq-manager.jar"]