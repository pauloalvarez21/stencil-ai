package com.gaelectronica.stencil_ai.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String detail
) {
    public static ErrorResponse of(int status, String error, String detail) {
        return new ErrorResponse(LocalDateTime.now(), status, error, detail);
    }
}
