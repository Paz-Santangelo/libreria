package com.prueba_tecnica.libreria.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class ErrorMessageResponseDTO {
    private HttpStatus status;
    private String mensaje;
}
