package com.cptrans.consulta.placa.modules.veiculos.shared.repository;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Especie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecieRepository extends JpaRepository<Especie, String> {
}

