package pw.gmvr.database;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Entity
@Table(name = "problems")
public class Problem {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Enumerated(EnumType.ORDINAL)
    private Status status;
    private String problem;
    private String solution;

    public Problem() {
    }
    public Problem(String problem) {
        this.status = Status.OPENED;
        this.problem = problem;
    }

    public Long getId() {
        return id;
    }
    public Status getStatus() {
        return status;
    }
    public String getProblem() {
        return problem;
    }
    public String getSolution() {
        return solution;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}