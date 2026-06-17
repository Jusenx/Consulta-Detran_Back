package com.cptrans.consulta.placa.modules.auth.exception;


import com.cptrans.consulta.placa.shared.dto.SystemResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthExceptions {
    
    public static class UsuarioNaoAutenticado extends AuthenticationException {
        public UsuarioNaoAutenticado() {
            super("Usuario não autenticado.");
        }
    }
    
    public static class UsuarioNaoAutorizado extends AuthorizationDeniedException {
        public UsuarioNaoAutorizado() {
            super("Usuario não autorizado.");
        }
    }
    
    public static class CredenciaisInvalidas extends BadCredentialsException {
        public CredenciaisInvalidas() {
            super("Credenciais inválidas.");
        }
    }

    public static class CodigoRecuperacaoInvalidoOuExpirado extends IllegalArgumentException {
        public CodigoRecuperacaoInvalidoOuExpirado() {
            super("Credenciais inválidas ou o Código de recuperação está inválido ou expirado.");
        }
    }

    public static class UsernameOuEMailException extends IllegalArgumentException {
        public UsernameOuEMailException() {
            super("É necessário fornecer um username OU email válido.");
        }
    }
    
    @ExceptionHandler(UsuarioNaoAutenticado.class)
    public ResponseEntity<SystemResponseDTO> handleUnauthorizedException(UsuarioNaoAutenticado ex) {
        SystemResponseDTO response = new SystemResponseDTO(401, ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(UsuarioNaoAutorizado.class)
    public ResponseEntity<SystemResponseDTO> handleUnauthorizedException(UsuarioNaoAutorizado ex) {
        SystemResponseDTO response = new SystemResponseDTO(403, ex.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(CredenciaisInvalidas.class)
    public ResponseEntity<SystemResponseDTO> handleBadCredentialsException(CredenciaisInvalidas ex) {
        SystemResponseDTO response = new SystemResponseDTO(401, ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(UsernameOuEMailException.class)
    public ResponseEntity<SystemResponseDTO> handleBadCredentialsException(UsernameOuEMailException ex) {
        SystemResponseDTO response = new SystemResponseDTO(400, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(CodigoRecuperacaoInvalidoOuExpirado.class)
    public ResponseEntity<SystemResponseDTO> handleCodigoRecuperacaoInvalidoOuExpiradoException(CodigoRecuperacaoInvalidoOuExpirado ex) {
        SystemResponseDTO response = new SystemResponseDTO(400, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}