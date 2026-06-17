package com.cptrans.consulta.placa.modules.veiculos.shared.repository;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Cor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CorRepository extends JpaRepository<Cor, String> {}

