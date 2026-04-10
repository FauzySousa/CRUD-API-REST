package com.fauzydev.crud.exception.dtoexception;

import java.time.OffsetDateTime;

public record ErroResponse(
    String error,
    String message,
    int status,
    OffsetDateTime timestamp
) {}
