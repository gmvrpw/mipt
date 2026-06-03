package pw.gmvr.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pw.gmvr.dto.request.ConsumeMessageRequestDto;
import pw.gmvr.service.MessageService;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping("/consume")
    public ResponseEntity<Void> consumeMessage(@RequestBody ConsumeMessageRequestDto messageDto) {
        messageService.consumeMessage(messageDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

