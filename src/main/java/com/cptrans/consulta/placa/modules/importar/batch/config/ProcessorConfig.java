package com.cptrans.consulta.placa.modules.importar.batch.config;

import com.cptrans.consulta.placa.modules.veiculos.models.Veiculo;
import com.cptrans.consulta.placa.modules.veiculos.parser.VeiculoParser;
import com.cptrans.consulta.placa.modules.veiculos.parser.VeiculoRaw;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Categoria;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Cor;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Especie;
import com.cptrans.consulta.placa.modules.veiculos.shared.models.Tipo;
import com.cptrans.consulta.placa.modules.veiculos.shared.service.DominioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProcessorConfig {

    private static final Logger log = LoggerFactory.getLogger(ProcessorConfig.class);

    private final DominioService dominioService;

    public ProcessorConfig(DominioService dominioService) {
        this.dominioService = dominioService;
    }

    /**
     * Converte linha bruta (String) em entidade Veiculo.
     * Retornar null descarta o item silenciosamente (Spring Batch ignora nulls do processor).
     * Linhas vazias e com erro de parse são puladas sem abortar o job.
     */
    @Bean
    public ItemProcessor<String, Veiculo> processor() {
        return linha -> {
            if (linha == null || linha.isBlank()) return null;

            try {
                VeiculoRaw raw = VeiculoParser.parse(linha);

                // Placa é o identificador mínimo — linha sem placa é inválida
                if (raw.getPlaca() == null || raw.getPlaca().isBlank()) return null;

                Cor cor           = dominioService.buscarOuCriarCor(raw.getCodigoCor(), raw.getCor());
                Tipo tipo         = dominioService.buscarOuCriarTipo(raw.getCodigoTipo(), raw.getTipo());
                Categoria cat     = dominioService.buscarOuCriarCategoria(raw.getCodigoCategoria(), raw.getCategoria());
                Especie esp       = dominioService.buscarOuCriarEspecie(raw.getCodigoEspecie(), raw.getEspecie());

                return new Veiculo(
                        raw.getRenavam(),
                        raw.getPlaca().trim(),
                        raw.getRegistro(),
                        raw.getModelo(),
                        cor, tipo, cat, esp,
                        raw.getMunicipio()
                );

            } catch (Exception e) {
                log.warn("Linha ignorada por erro de parse: {}", linha, e);
                return null;
            }
        };
    }
}
