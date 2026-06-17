package com.cptrans.consulta.placa.shared.exceptions;

import com.cptrans.consulta.placa.shared.dto.SystemResponseDTO;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
    
    public Integer statusCode;

    public static class FiltrosDeDataInvalidosException extends IllegalArgumentException {
        public FiltrosDeDataInvalidosException(String message) {
            super(message); 
        }
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<SystemResponseDTO> handleUnauthorizedException(AuthorizationDeniedException ex) {
        SystemResponseDTO response = new SystemResponseDTO(403, "Usuario não autorizado.");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<SystemResponseDTO> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
                SystemResponseDTO response = new SystemResponseDTO(409, "Integridade de dados violada. Operação cancelada.");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<SystemResponseDTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        if (ex.getAllErrors().isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new SystemResponseDTO(400, "Algum campo informado é inválido."));
        SystemResponseDTO response = new SystemResponseDTO(400, ex.getAllErrors().get(0).getDefaultMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(FiltrosDeDataInvalidosException.class)
    public ResponseEntity<SystemResponseDTO> handleFiltrosDeDataInvalidosException(FiltrosDeDataInvalidosException ex) {
        SystemResponseDTO response = new SystemResponseDTO(400, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
