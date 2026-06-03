package pw.gmvr.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pw.gmvr.database.Message;
import pw.gmvr.dto.request.ConsumeMessageRequestDto;
import pw.gmvr.repository.MessageRepository;

@Slf4j
@Service
public class MessageService {
    @Autowired
    MessageRepository messageRepository;

    public void consumeMessage(ConsumeMessageRequestDto messageDto) {
        Message message = messageRepository.getMessageByProducerNameAndAuthorAndText(messageDto.producerName(), messageDto.author(), messageDto.text());
        if (message != null) {
            log.debug("Получен дубликат (" + messageDto + ")");
            return;
        }
        messageRepository.save(new Message(messageDto.producerName(), messageDto.author(), messageDto.text()));
        log.debug("Сообщение получено (" + messageDto + ")");
    }
}
