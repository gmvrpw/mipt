package pw.gmvr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.json.JSONObject;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class ProblemDto implements Serializable {
    public ProblemDto(JSONObject problemJSON) {
        this.id = problemJSON.getNumber("id").longValue();
        this.problem = problemJSON.getString("problem");
    }
    public Long id;
    public String problem;
    public String solution;
}
