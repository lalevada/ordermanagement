package com.codetest.ordermanagement.api.error;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(LocalDateTime timestamp, String message, String request, List<String> errors) {
}