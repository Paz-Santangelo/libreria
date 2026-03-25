package com.prueba_tecnica.libreria.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    private final HttpStatus status;

    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
        this.status = HttpStatus.NOT_FOUND;
    }
}


