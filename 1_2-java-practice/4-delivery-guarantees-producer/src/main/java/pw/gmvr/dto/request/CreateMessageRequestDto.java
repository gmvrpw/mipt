package pw.gmvr.dto.request;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateMessageRequestDto {
    @Nullable
    public String author;
    @NotEmpty(message = "Необходимо указать текст сообщения")
    public String text;
}
