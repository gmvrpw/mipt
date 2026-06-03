package pw.gmvr.rabbitmq.container;

import org.json.JSONObject;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pw.gmvr.dto.ProblemDto;
import pw.gmvr.service.RequestService;

import java.util.logging.Logger;

@Component
public class ProblemContainer {
    @Autowired
    RequestService requestService;

    @Autowired
    AmqpTemplate template;

    @RabbitListener(queues = "opened")
    public void openedListener(String message) {
        ProblemDto problemDto = new ProblemDto(new JSONObject(message));

        JSONObject solvedProblemJSON = new JSONObject(requestService.solveProblem(problemDto));

        template.convertAndSend("solved", solvedProblemJSON.toString());
    }
}
