package pw.gmvr.request;

import jakarta.annotation.Nullable;

public record UsersRequestV2(@Deprecated @Nullable String login, @Nullable String loginV2, @Nullable String lastName,
                             @Nullable Integer ageStarts, @Nullable Integer ageEnds) {
}
