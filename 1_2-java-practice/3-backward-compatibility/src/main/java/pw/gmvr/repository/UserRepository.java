package pw.gmvr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pw.gmvr.database.User;

import java.util.ArrayList;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = "SELECT * FROM users", nativeQuery = true)
    ArrayList<User> getAllUsers();

    ArrayList<User> findByLoginLike(String loginLike);
    @Query(value = "SELECT * FROM users WHERE login SIMILAR TO ?1 AND age BETWEEN ?2 AND ?3", nativeQuery = true)
    ArrayList<User> findByLoginMatchesRegexAndAgeBetween(String loginRegex, Integer ageStarts, Integer ageEnds);
    @Query(value = "SELECT * FROM users WHERE login SIMILAR TO ?1 AND last_name = ?2 AND age BETWEEN ?3 AND ?4", nativeQuery = true)
    ArrayList<User> findByLoginMatchesRegexAndLastNameAndAgeBetween(String loginRegex, String lastName, Integer ageStarts, Integer ageEnds);
}