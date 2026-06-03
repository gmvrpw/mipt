package pw.gmvr.responce;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UsersResponseV2(@NotNull List<String> users, @NotNull Long totalCount) {
}
