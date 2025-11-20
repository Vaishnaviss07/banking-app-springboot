package net.java.banking_app.exception;

import java.time.LocalDateTime;

public record ErrorDetalis(LocalDateTime timestamp,
                           String message,
                           String details,
                           String errorCode) {
}
