package com.cptrans.consulta.placa.modules.veiculos.shared.repository;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, String> {
}

