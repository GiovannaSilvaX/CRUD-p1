package org.example.dtos;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String path,
        String message,
        String error,
        int status
) {
}
