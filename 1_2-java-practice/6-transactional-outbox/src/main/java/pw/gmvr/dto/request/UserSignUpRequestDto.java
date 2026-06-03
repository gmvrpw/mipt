package pw.gmvr.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record UserSignUpRequestDto(
        @NotEmpty(message = "Укажите логин")
            String login,
        @NotEmpty(message = "Укажите пароль")
        @Size(min = 8, message = "Пароль должен содержать не менее 8 символов")
        @Size(max = 32, message = "Пароль должен содержать не более 32 символов")
            String password
) { }
