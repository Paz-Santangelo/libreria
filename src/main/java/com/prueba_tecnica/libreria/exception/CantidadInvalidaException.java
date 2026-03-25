package com.prueba_tecnica.libreria.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CantidadInvalidaException extends RuntimeException {

    private final HttpStatus status;

    public CantidadInvalidaException(String mensaje) {
        super(mensaje);
        this.status = HttpStatus.BAD_REQUEST;
    }
}

