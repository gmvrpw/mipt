package pw.gmvr.service;

import org.json.JSONObject;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pw.gmvr.database.Problem;
import pw.gmvr.database.Status;
import pw.gmvr.dto.ProblemDto;
import pw.gmvr.exception.ProblemNotFoundException;
import pw.gmvr.rabbitmq.container.ProblemContainer;
import pw.gmvr.repository.ProblemRepository;

import java.util.logging.Logger;

@Service
public class ProblemService {
    Logger logger = Logger.getLogger(String.valueOf(ProblemContainer.class));

    @Autowired
    AmqpTemplate template;

    @Autowired
    ProblemRepository problemRepository;

    public ProblemDto getProblem(Long problemId) throws ProblemNotFoundException {
        Problem problem = problemRepository.getProblemById(problemId);
        if (problem == null) {
            throw new ProblemNotFoundException();
        }
        return new ProblemDto(problem);
    }

    public ProblemDto createProblem(ProblemDto problemDto) {
        Problem problem = problemRepository.save(new Problem(problemDto.problem));
        problemDto.id = problem.getId();
        problemDto.status = problem.getStatus().toString();

        JSONObject problemJSON = new JSONObject(problemDto);

        template.convertAndSend("opened", problemJSON.toString());

        return problemDto;
    }

    public void solveProblem(ProblemDto problemDto) {
        Problem problem = problemRepository.getProblemById(problemDto.id);
        problem.setSolution(problemDto.solution);
        problem.setStatus(Status.SOLVED);

        problemRepository.save(problem);
    }
}
