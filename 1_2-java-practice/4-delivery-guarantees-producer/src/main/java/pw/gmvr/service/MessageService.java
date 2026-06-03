package pw.gmvr.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pw.gmvr.Utils;
import pw.gmvr.dto.request.CreateMessageRequestDto;
import pw.gmvr.dto.request.ProduceMessageRequestDto;
import pw.gmvr.dto.response.ProduceMessageResponseDto;

@Slf4j
@Service
public class MessageService {

    final static String producerName = "Лучшие сообщения";

    @Value("${consumer.url}")
    private String consumerUrl;

    RestTemplate restTemplate = new RestTemplate();

    public void produceMessage(CreateMessageRequestDto messageRequestDto) {

        ProduceMessageRequestDto message = new ProduceMessageRequestDto(
                producerName,
                messageRequestDto.author,
                messageRequestDto.text
        );

        HttpEntity<ProduceMessageRequestDto> request = new HttpEntity<>(message);
        Utils.doWithSyncRetry(() -> {
            log.debug("Вызываю " + consumerUrl + ", сообщение: " + message);
            return restTemplate.exchange(consumerUrl, HttpMethod.POST, request, ProduceMessageResponseDto.class);
        }, 3);
    }
}
