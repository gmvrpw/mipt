FROM gradle:7.6.1-jdk17 AS builder
COPY . /4-delivery-guarantees-consumer
WORKDIR /4-delivery-guarantees-consumer
RUN gradle build --no-daemon

FROM openjdk:17
COPY --from=builder /4-delivery-guarantees-consumer/build/libs/*.jar /consumer/4-delivery-guarantees-consumer.jar
WORKDIR /consumer/
ENTRYPOINT ["java", "-jar", "4-delivery-guarantees-consumer.jar"]