FROM gradle:7.6.1-jdk17 AS builder
COPY . /2-rabbitmq-worker
WORKDIR /2-rabbitmq-worker
RUN gradle build --no-daemon

FROM openjdk:17
COPY --from=builder /2-rabbitmq-worker/build/libs/*.jar /worker/2-rabbitmq-worker.jar
WORKDIR /worker/
ENTRYPOINT ["java", "-jar", "2-rabbitmq-worker.jar"]