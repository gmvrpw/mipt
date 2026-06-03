package pw.gmvr.responce;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.List;

public record UsersResponseV3(@NotNull List<String> users, @NotNull List<User> usersV2, @NotNull Long totalCount) {
        public record User(String login, String name, String lastName, String middleName) {
    }
}
