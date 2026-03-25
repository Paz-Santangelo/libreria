package com.prueba_tecnica.libreria.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
public class PlazoCambioVencidoException extends RuntimeException {

    private final HttpStatus status;

    public PlazoCambioVencidoException(String mensaje) {
        super(mensaje);
        this.status = HttpStatus.UNPROCESSABLE_ENTITY;
    }
}

