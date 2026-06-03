package pw.gmvr.rabbitmq.container;

import org.json.JSONObject;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pw.gmvr.dto.ProblemDto;
import pw.gmvr.service.ProblemService;

@Component
public class ProblemContainer {
    @Autowired
    ProblemService problemService;

    @RabbitListener(queues = "solved")
    public void responseListener(String message) {
        ProblemDto problemDto = new ProblemDto(new JSONObject(message));
        problemService.solveProblem(problemDto);
    }
}
