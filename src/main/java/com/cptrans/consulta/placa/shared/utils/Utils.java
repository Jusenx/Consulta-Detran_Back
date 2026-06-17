package com.cptrans.consulta.placa.shared.utils;

import org.springframework.stereotype.Component;

@Component
public class Utils {
    
    public static boolean isNumerico(String valor) {
        if (valor == null || valor.isEmpty()) {
            return false;
        }
        
        boolean isNumerico = valor.chars().allMatch(Character::isDigit);
        return isNumerico;
    }
}
