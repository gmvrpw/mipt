package pw.gmvr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pw.gmvr.database.OutboxMessage;

import java.util.List;

@Repository
public interface OutboxRepository extends JpaRepository<OutboxMessage, Long> {
    @Query(value = "SELECT * FROM outbox FOR UPDATE SKIP LOCKED", nativeQuery = true)
    List<OutboxMessage> getMessages();

    void removeById(Long id);
}