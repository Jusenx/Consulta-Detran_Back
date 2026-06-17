package com.cptrans.consulta.placa.modules.importar.dto;

public record ResultadoImportacao(

        long lidos,
        long salvos,
        long ignorados,
        long erros,
        String status

) {}
