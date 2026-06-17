package com.cptrans.consulta.placa.shared.utils;

import com.cptrans.consulta.placa.modules.auth.exception.AuthExceptions;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AuthUtils {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private AuthUtils() {
        // Construtor privado para evitar instânciação
    }

    public static String gerarCodigoRecuperacao() {
        int number = 100000 + SECURE_RANDOM.nextInt(900000);
        return String.valueOf(number);
    }

    public static void validarCampoUsernameOuEmail(String username, String email) {
        if(username == null || username.isBlank() && (email == null || email.isBlank())) {
            throw new AuthExceptions.UsernameOuEMailException();
        }
        if(username != null && !username.isBlank() && email != null && !email.isBlank()) {
            throw new AuthExceptions.UsernameOuEMailException();
        }
    }
}
