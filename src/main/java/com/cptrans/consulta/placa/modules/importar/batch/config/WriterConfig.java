package com.cptrans.consulta.placa.modules.importar.batch.config;


import com.cptrans.consulta.placa.modules.importar.batch.support.ImportacaoContadores;
import com.cptrans.consulta.placa.modules.veiculos.models.Veiculo;
import com.cptrans.consulta.placa.modules.veiculos.repository.VeiculoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class WriterConfig {
    private static final Logger log = LoggerFactory.getLogger(WriterConfig.class);

    @Bean
    @StepScope
    public ItemWriter<Veiculo> writer(VeiculoRepository repository, ImportacaoContadores contadores) {
        return chunk -> {
            List<Veiculo> novos = new ArrayList<>(chunk.getItems());

            List<String> placas   = novos.stream().map(Veiculo::getPlaca).toList();
            List<String> renavams = novos.stream().map(Veiculo::getRenavam).toList();

            Map<String, Veiculo> mapaPlaca = repository.findByPlacaIn(placas)
                    .stream()
                    .collect(Collectors.toMap(Veiculo::getPlaca, v -> v));

            Map<String, Veiculo> mapaRenavam = repository.findByRenavamIn(renavams)
                    .stream()
                    .collect(Collectors.toMap(Veiculo::getRenavam, v -> v));

            List<Veiculo> paraSalvar = new ArrayList<>();

            for (Veiculo novo : novos) {
                Veiculo existente = mapaPlaca.getOrDefault(
                        novo.getPlaca(),
                        mapaRenavam.get(novo.getRenavam())
                );

                if (existente != null) {
                    boolean igual = existente.equals(novo);
                    log.debug("Placa: {} | Encontrado no banco: true | Igual: {}", novo.getPlaca(), igual);
                    if (!igual) {
                        existente.setPlaca(novo.getPlaca());
                        existente.setModelo(novo.getModelo());
                        existente.setCor(novo.getCor());
                        existente.setTipo(novo.getTipo());
                        existente.setCategoria(novo.getCategoria());
                        existente.setEspecie(novo.getEspecie());
                        existente.setMunicipio(novo.getMunicipio());
                        paraSalvar.add(existente);
                        contadores.incrementarAtualizados();
                    } else {
                        contadores.incrementarIgnorados();
                    }
                } else {
                    log.debug("Placa: {} | Encontrado no banco: false", novo.getPlaca());
                    paraSalvar.add(novo);
                    contadores.incrementarInseridos();
                }
            }
            repository.saveAll(paraSalvar);
        };
    }
}
