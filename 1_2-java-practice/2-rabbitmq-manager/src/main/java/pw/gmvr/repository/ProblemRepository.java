package pw.gmvr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pw.gmvr.database.Problem;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    Problem getProblemById(Long id);
}