package com.cptrans.consulta.placa.enums;
public enum AutoridadeEnum {
    USUARIO("usuario", "usuario"),
    ADMIN("admin", "admin"),

    PLACA_CONSULTAR("placa", "consultar"),

    RENAVAM_CONSULTAR("renavam", "consultar");


    private final String modulo;
    private final String funcionalidade;


    AutoridadeEnum(String modulo, String funcionalidade) {
        this.modulo = modulo;
        this.funcionalidade = funcionalidade;
    }

    public static AutoridadeEnum byModuloEFuncionalidade(String modulo, String funcionalidade) {
        if (modulo == null || modulo.trim().isBlank() || funcionalidade == null || funcionalidade.trim().isBlank()) return null;
        modulo = modulo.trim(); 
        funcionalidade = funcionalidade.trim();
        return switch (modulo) {
            case "placa" -> switch (funcionalidade) {
                case "consultar" -> PLACA_CONSULTAR;
                default -> null;
            };

            case "renavam" -> switch (funcionalidade) {
                case "consultar" -> RENAVAM_CONSULTAR;
                default -> null;
            };

            default -> null;
        };
    }

    public String getModulo() {
        return modulo;
    }

    public String getFuncionalidade() {
        return funcionalidade;
    }

}