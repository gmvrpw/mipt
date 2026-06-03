package pw.gmvr.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.json.JSONObject;
import pw.gmvr.database.Problem;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class ProblemDto implements Serializable {
    public ProblemDto(Problem problem) {
        this.id = problem.getId();
        this.status = problem.getStatus().toString();
        this.problem = problem.getProblem();
        this.solution = problem.getSolution();
    }
    public ProblemDto(JSONObject problemJSON) {
        this.id = problemJSON.getNumber("id").longValue();
        this.solution = problemJSON.getString("solution");
    }
    public Long id;
    public String status;

    @NotEmpty(message = "Необходимо указать вопрос, на который вы хотите получить ответ")
    public String problem;
    public String solution;
}
