package pw.gmvr.responce;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UsersResponseV1(@NotNull List<String> users) {
}
