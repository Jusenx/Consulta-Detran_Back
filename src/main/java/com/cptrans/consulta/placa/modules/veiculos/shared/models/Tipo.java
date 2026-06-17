package com.cptrans.consulta.placa.modules.veiculos.shared.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name = "tipos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tipo {
    @Id
    private String codigo;
    private String descricao;
    private boolean descoberta;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tipo t)) return false;
        return Objects.equals(codigo, t.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}