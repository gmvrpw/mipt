FROM gradle:7.6.1-jdk17 AS builder
COPY . /6-transactional-outbox
WORKDIR /6-transactional-outbox
RUN gradle build --no-daemon

FROM openjdk:17
COPY --from=builder /6-transactional-outbox/build/libs/*.jar /6-transactional-outbox.jar
WORKDIR /
ENTRYPOINT ["java", "-jar", "6-transactional-outbox.jar"]