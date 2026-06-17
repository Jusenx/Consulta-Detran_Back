package com.cptrans.consulta.placa.modules.veiculos.shared.service;

import com.cptrans.consulta.placa.modules.veiculos.shared.models.Categoria;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Cor;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Especie;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Tipo;
import com.cptrans.consulta.placa.modules.veiculos.shared.repository.CategoriaRepository;
import com.cptrans.consulta.placa.modules.veiculos.shared.repository.CorRepository;
import com.cptrans.consulta.placa.modules.veiculos.shared.repository.EspecieRepository;
import com.cptrans.consulta.placa.modules.veiculos.shared.repository.TipoRepository;
import org.springframework.stereotype.Service;

@Service
public class DominioService {

    private final CorRepository corRepo;
    private final TipoRepository tipoRepo;
    private final CategoriaRepository categoriaRepo;
    private final EspecieRepository especieRepo;

    public DominioService(CorRepository corRepo, TipoRepository tipoRepo,
                          CategoriaRepository categoriaRepo, EspecieRepository especieRepo) {
        this.corRepo = corRepo;
        this.tipoRepo = tipoRepo;
        this.categoriaRepo = categoriaRepo;
        this.especieRepo = especieRepo;
    }

    public Cor buscarOuCriarCor(String codigo, String descricao) {
        return corRepo.findById(codigo)
                .orElseGet(() -> corRepo.save(new Cor(codigo, descricao, true)));
    }

    public Tipo buscarOuCriarTipo(String codigo, String descricao) {
        return tipoRepo.findById(codigo)
                .orElseGet(() -> tipoRepo.save(new Tipo(codigo, descricao, true)));
    }

    public Categoria buscarOuCriarCategoria(String codigo, String descricao) {
        return categoriaRepo.findById(codigo)
                .orElseGet(() -> categoriaRepo.save(new Categoria(codigo, descricao, true)));
    }

    public Especie buscarOuCriarEspecie(String codigo, String descricao) {
        return especieRepo.findById(codigo)
                .orElseGet(() -> especieRepo.save(new Especie(codigo, descricao, true)));
    }
}