package com.cptrans.consulta.placa.modules.veiculos.shared.repository;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoRepository extends JpaRepository<Tipo, String> {
}