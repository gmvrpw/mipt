package pw.gmvr.dto;

import java.time.OffsetDateTime;

public record ApiErrorDto(OffsetDateTime dateOccurred, String message) {
}

