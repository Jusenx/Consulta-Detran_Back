package com.cptrans.consulta.placa.modules.veiculos.parser;

public class VeiculoParser {

    public static VeiculoRaw parse(String linha) {

        String renavam        = safeSubstring(linha, 0, 11);
        String placa          = safeSubstring(linha, 11, 18);
        String registro       = safeSubstring(linha, 25, 32);
        String modelo         = safeSubstring(linha, 32, 56).trim();

        String codigoCor      = safeSubstring(linha, 57, 60);
        String cor            = safeSubstring(linha, 60, 69).trim();

        String codigoTipo     = safeSubstring(linha, 70, 73);
        String tipo           = safeSubstring(linha, 73, 90).trim();

        String codigoCategoria = safeSubstring(linha, 90, 93).trim();
        String categoria       = safeSubstring(linha, 93, 104).trim();

        String codigoEspecie  = safeSubstring(linha, 105, 106).trim();
        String especie        = safeSubstring(linha, 106, 116).trim();

        String municipio      = safeSubstring(linha, 115, 121).trim();

        return new VeiculoRaw(
                renavam, placa, registro, modelo, municipio,
                codigoCor, cor,
                codigoTipo, tipo,
                codigoCategoria, categoria,
                codigoEspecie, especie
        );
    }

    private static String safeSubstring(String str, int start, int end) {
        if (str.length() < start) return "";
        return str.substring(start, Math.min(end, str.length()));
    }
}