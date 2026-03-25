package com.prueba_tecnica.libreria.exception;

import com.prueba_tecnica.libreria.dto.response.ErrorMessageResponseDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    // Maneja cuando no se encuentra cualquier recurso (Sucursal, Producto, etc.)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessageResponseDTO> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ErrorMessageResponseDTO error = new ErrorMessageResponseDTO(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    // Maneja cuando no hay stock suficiente para realizar una venta
    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<ErrorMessageResponseDTO> handleStockInsuficienteException(StockInsuficienteException ex) {
        ErrorMessageResponseDTO error = new ErrorMessageResponseDTO(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    // Maneja cuando se intenta crear un recurso que ya existe
    @ExceptionHandler(RecursoYaExisteException.class)
    public ResponseEntity<ErrorMessageResponseDTO> handleRecursoYaExisteException(RecursoYaExisteException ex) {
        ErrorMessageResponseDTO error = new ErrorMessageResponseDTO(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    // Maneja cuando se envía una cantidad inválida (negativa o cero) al sumar stock
    @ExceptionHandler(CantidadInvalidaException.class)
    public ResponseEntity<ErrorMessageResponseDTO> handleCantidadInvalidaException(CantidadInvalidaException ex) {
        ErrorMessageResponseDTO error = new ErrorMessageResponseDTO(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    // Maneja cuando se intenta reemplazar un producto fuera del plazo permitido (3 días)
    @ExceptionHandler(PlazoCambioVencidoException.class)
    public ResponseEntity<ErrorMessageResponseDTO> handlePlazoCambioVencidoException(PlazoCambioVencidoException ex) {
        ErrorMessageResponseDTO error = new ErrorMessageResponseDTO(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    // Maneja errores de validación — devuelve un JSON dinámico con cada campo y su mensaje
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        Map<String, Object> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

}



