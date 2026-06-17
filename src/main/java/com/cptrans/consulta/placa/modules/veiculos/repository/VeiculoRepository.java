package com.cptrans.consulta.placa.modules.veiculos.repository;

import com.cptrans.consulta.placa.modules.veiculos.models.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    Optional<Veiculo> findByPlaca(String placa);
    Optional<Veiculo> findByRenavam(String renavam);
    List<Veiculo> findByPlacaIn(List<String> placas);
    List<Veiculo> findByRenavamIn(List<String> renavams);
}
