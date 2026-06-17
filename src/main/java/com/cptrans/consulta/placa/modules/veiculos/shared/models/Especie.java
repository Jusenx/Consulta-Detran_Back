package com.cptrans.consulta.placa.modules.veiculos.shared.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name = "especies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Especie {
    @Id
    private String codigo;
    private String descricao;
    private boolean descoberta;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Especie e)) return false;
        return Objects.equals(codigo, e.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
