package com.cptrans.consulta.placa.shared.utils;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
public class StringUtils {
    
    public static String formatarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Campo 'nome' deve ser preenchido.");
        nome = nome.trim();
        String nomeFormatado = " ";
        List<String> preposicoes = List.of("de", "da", "do", "das", "dos");

        for (String n : nome.split(" ")){
            n = n.trim();
            if (!preposicoes.contains(n.toLowerCase()) && n.length() > 0) {
                nomeFormatado += n.substring(0, 1).toUpperCase() + n.substring(1).toLowerCase() + " ";
            }
            else if (!n.isBlank()) {
                nomeFormatado += n.toLowerCase() + " ";
            }
        }

        return nomeFormatado.trim();
    }

     public static String corrigirEncoding(String texto) {
        if (texto == null) return null;

        byte[] bytes = texto.getBytes(StandardCharsets.ISO_8859_1);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
