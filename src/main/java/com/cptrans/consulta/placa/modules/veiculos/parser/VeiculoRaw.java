package com.cptrans.consulta.placa.modules.veiculos.parser;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VeiculoRaw {
    private String renavam;
    private String placa;
    private String registro;
    private String modelo;
    private String municipio;

    private String codigoCor;
    private String cor;

    private String codigoTipo;
    private String tipo;

    private String codigoCategoria;
    private String categoria;

    private String codigoEspecie;
    private String especie;
}