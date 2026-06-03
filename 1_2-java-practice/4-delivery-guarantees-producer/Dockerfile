FROM gradle:7.6.1-jdk17 AS builder
COPY . /4-delivery-guarantees-producer
WORKDIR /4-delivery-guarantees-producer
RUN gradle build --no-daemon

FROM openjdk:17
COPY --from=builder /4-delivery-guarantees-producer/build/libs/*.jar /producer/4-delivery-guarantees-producer.jar
WORKDIR /producer/
ENTRYPOINT ["java", "-jar", "4-delivery-guarantees-producer.jar"]