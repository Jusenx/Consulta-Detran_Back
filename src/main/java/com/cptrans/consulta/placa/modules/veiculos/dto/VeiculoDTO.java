package com.cptrans.consulta.placa.modules.veiculos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VeiculoDTO {
    private String placa;
    private String renavam;
    private String registro;
    private String modelo;
    private String municipio;

    private String cor;
    private String tipo;
    private String categoria;
    private String especie;
}