package com.fauzydev.crud.exception.dtoexception;

import java.time.OffsetDateTime;
import java.util.List;

public record ValidacaoNegocio(
    String error,
    String message,
    int status,
    OffsetDateTime timestamp,
    List<String> erros
) {}
