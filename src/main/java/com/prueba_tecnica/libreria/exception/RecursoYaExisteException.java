package com.prueba_tecnica.libreria.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.CONFLICT)
public class RecursoYaExisteException extends RuntimeException {

    private final HttpStatus status;

    public RecursoYaExisteException(String mensaje) {
        super(mensaje);
        this.status = HttpStatus.CONFLICT;
    }
}

