package pw.gmvr.rabbitmq;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfiguration {
    @Bean
    public Queue openedQueue() {
        return new Queue("opened");
    }

    @Bean
    public Queue solvedQueue() {
        return new Queue("solved");
    }
}
