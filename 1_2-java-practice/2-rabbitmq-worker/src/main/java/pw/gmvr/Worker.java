package pw.gmvr;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class Worker {

    public static void main(String[] args) {
        SpringApplication.run(Worker.class, args);
    }

}

