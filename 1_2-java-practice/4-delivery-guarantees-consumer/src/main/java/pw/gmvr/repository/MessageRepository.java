package pw.gmvr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pw.gmvr.database.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    Message getMessageByProducerNameAndAuthorAndText(String producerName, String author, String text);
}