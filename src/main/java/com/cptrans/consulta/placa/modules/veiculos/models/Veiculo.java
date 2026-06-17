package com.cptrans.consulta.placa.modules.veiculos.models;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Categoria;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Cor;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Especie;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Tipo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "veiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String renavam;

    @Column(unique = true, nullable = false)
    private String placa;

    private String registro;
    private String modelo;

    @ManyToOne
    @JoinColumn(name = "codigo_cor")
    private Cor cor;

    @ManyToOne
    @JoinColumn(name = "codigo_tipo")
    private Tipo tipo;

    @ManyToOne
    @JoinColumn(name = "codigo_categoria")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "codigo_especie")
    private Especie especie;

    private String municipio;

    public Veiculo(String renavam, String placa, String registro, String modelo,
                   Cor cor, Tipo tipo, Categoria categoria, Especie especie, String municipio) {
        this.renavam = renavam;
        this.placa = placa;
        this.registro = registro;
        this.modelo = modelo;
        this.cor = cor;
        this.tipo = tipo;
        this.categoria = categoria;
        this.especie = especie;
        this.municipio = municipio;
    }

    /**
     * Compara apenas campos de negócio — ignora o id.
     * Necessário para o writer detectar se o veículo mudou
     * antes de decidir se salva ou descarta como duplicado.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Veiculo v)) return false;
        return Objects.equals(renavam, v.renavam)
                && Objects.equals(placa, v.placa)
                && Objects.equals(registro, v.registro)
                && Objects.equals(modelo, v.modelo)
                && Objects.equals(municipio, v.municipio)
                && Objects.equals(cor, v.cor)
                && Objects.equals(tipo, v.tipo)
                && Objects.equals(categoria, v.categoria)
                && Objects.equals(especie, v.especie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(renavam, placa, registro, modelo, municipio, cor, tipo, categoria, especie);
    }
}