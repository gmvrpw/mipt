package pw.gmvr;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class Manager {

    public static void main(String[] args) {
        SpringApplication.run(Manager.class, args);
    }

}

