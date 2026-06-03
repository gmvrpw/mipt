package pw.gmvr.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pw.gmvr.database.User;
import pw.gmvr.dto.ApiErrorDto;
import pw.gmvr.dto.UserDto;
import pw.gmvr.dto.request.UserSignUpRequestDto;
import pw.gmvr.dto.response.UserSignUpResponseDto;
import pw.gmvr.exception.UserAlreadyExistException;
import pw.gmvr.service.UserService;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService messageService;

    @PostMapping
    public ResponseEntity<UserSignUpResponseDto> produceMessage(@Valid @RequestBody UserSignUpRequestDto userSignUpRequestDto) throws UserAlreadyExistException {
        User user = messageService.signUp(new UserDto(
                userSignUpRequestDto.getLogin(),
                userSignUpRequestDto.getPassword()
        ));
        return new ResponseEntity<>(new UserSignUpResponseDto(user.getLogin()), HttpStatus.OK);
    }

    @ExceptionHandler
    public ResponseEntity<ApiErrorDto> userAlreadyExistExceptionHandler(UserAlreadyExistException ex) {
        return new ResponseEntity<>(
                new ApiErrorDto(OffsetDateTime.now(), ex.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler
    public ResponseEntity<ApiErrorDto> argumentsValidationExceptionHandler(MethodArgumentNotValidException ex) {
        return new ResponseEntity<>(
                new ApiErrorDto(OffsetDateTime.now(), ex.getBindingResult().getAllErrors().get(0).getDefaultMessage()),
                HttpStatus.BAD_REQUEST
        );
    }
}

