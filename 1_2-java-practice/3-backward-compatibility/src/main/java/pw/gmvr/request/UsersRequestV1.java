package pw.gmvr.request;

import jakarta.annotation.Nullable;
import lombok.Getter;

public record UsersRequestV1(@Getter @Nullable String login) {
}
