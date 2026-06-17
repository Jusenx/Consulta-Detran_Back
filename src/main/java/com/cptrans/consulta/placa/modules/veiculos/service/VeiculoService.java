package com.cptrans.consulta.placa.modules.veiculos.service;

import com.cptrans.consulta.placa.modules.veiculos.dto.VeiculoDTO;
import com.cptrans.consulta.placa.modules.veiculos.exception.VeiculoExceptions;
import com.cptrans.consulta.placa.modules.veiculos.models.Veiculo;
import com.cptrans.consulta.placa.modules.veiculos.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public VeiculoDTO buscarPorPlaca(String placa) {
        Veiculo v = repository.findByPlaca(placa.toUpperCase())
                .orElseThrow(() -> new VeiculoExceptions("Veículo não encontrado para placa: " + placa));
        return toDTO(v);
    }

    public VeiculoDTO buscarPorRenavam(String renavam) {
        Veiculo v = repository.findByRenavam(renavam)
                .orElseThrow(() -> new VeiculoExceptions("Veículo não encontrado para renavam: " + renavam));
        return toDTO(v);
    }

    private VeiculoDTO toDTO(Veiculo v) {
        return new VeiculoDTO(
                v.getPlaca(),
                v.getRenavam(),
                v.getRegistro(),
                v.getModelo(),
                v.getMunicipio(),
                v.getCor().getDescricao(),
                v.getTipo().getDescricao(),
                v.getCategoria().getDescricao(),
                v.getEspecie().getDescricao()
        );
    }
}
