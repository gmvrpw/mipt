package pw.gmvr.service;

import org.json.JSONObject;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pw.gmvr.database.OutboxMessage;
import pw.gmvr.dto.OutboxMessageDto;
import pw.gmvr.repository.OutboxRepository;

import java.util.List;

@Service
public class OutboxService {

    final private int rate = 15 * 1000; // проверяем раз в 15 секунд

    @Autowired
    AmqpTemplate template;

    @Autowired
    OutboxRepository outboxRepository;

    @Scheduled(fixedRate = rate)
    @Transactional
    public void sendOutbox() {
        List<OutboxMessage> messages = outboxRepository.getMessages();

        for (OutboxMessage message : messages) {
            template.convertAndSend("outbox", new JSONObject(new OutboxMessageDto(message.getLogin())).toString());
            outboxRepository.removeById(message.getId());
        }
    }
}
