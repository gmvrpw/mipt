package pw.gmvr.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pw.gmvr.dto.response.ApiErrorDto;
import pw.gmvr.dto.request.CreateMessageRequestDto;
import pw.gmvr.service.MessageService;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping("/produce")
    public ResponseEntity<Void> produceMessage(@Valid @RequestBody CreateMessageRequestDto messageDto) {
        messageService.produceMessage(messageDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @ExceptionHandler
    public ResponseEntity<ApiErrorDto> argumentsValidationExceptionHandler(MethodArgumentNotValidException ex) {
        return new ResponseEntity<>(
                new ApiErrorDto(OffsetDateTime.now(), ex.getBindingResult().getAllErrors().get(0).getDefaultMessage()),
                HttpStatus.BAD_REQUEST
        );
    }
}

