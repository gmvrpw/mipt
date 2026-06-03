package pw.gmvr.dto.response;

import java.time.OffsetDateTime;

public record ApiErrorDto(OffsetDateTime dateOccurred, String message) {
}

