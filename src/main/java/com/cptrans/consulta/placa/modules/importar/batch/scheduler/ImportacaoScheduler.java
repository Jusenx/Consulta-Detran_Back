package com.cptrans.consulta.placa.modules.importar.batch.scheduler;

import com.cptrans.consulta.placa.modules.importar.models.RegistroImportacao;
import com.cptrans.consulta.placa.modules.importar.service.ArquivoImportacaoService;
import com.cptrans.consulta.placa.modules.importar.service.RegistroImportService;
import com.cptrans.consulta.placa.modules.importar.batch.service.BatchImportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class ImportacaoScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(ImportacaoScheduler.class);

    private final RegistroImportService registroImportService;
    private final BatchImportService batchImportService;
    private final ArquivoImportacaoService arquivoImportacaoService;

    public ImportacaoScheduler(
            RegistroImportService registroImportService,
            BatchImportService batchImportService,
            ArquivoImportacaoService arquivoImportacaoService) {
        this.registroImportService = registroImportService;
        this.batchImportService = batchImportService;
        this.arquivoImportacaoService = arquivoImportacaoService;
    }

    @Async
    public void notificarNovoPendente() {
        log.info("[Scheduler] Novo pendente notificado, iniciando processamento imediato.");
        executar();
    }

    @Scheduled(fixedDelayString = "${veiculo.import.interval-ms:300000}")
    public void executar() {

        Optional<RegistroImportacao> registroOpt =
                registroImportService.buscarProximoPendente();

        if (registroOpt.isEmpty()) {
            log.info("[Scheduler] Nenhum arquivo pendente.");
            return;
        }

        while (registroOpt.isPresent()) {
            RegistroImportacao registro = registroOpt.get();
            log.info("[Scheduler] Iniciando processamento: {}", registro.getNomeArquivo());
            processar(registro);
            registroOpt = registroImportService.buscarProximoPendente();
        }

        log.info("[Scheduler] Fila de pendentes concluída.");
    }

    private void processar(RegistroImportacao registro) {
        try {
            // 1. marca como processando
            registroImportService.marcarProcessando(registro.getId());

            // 2. executa batch
            var resultado = batchImportService.executar(registro);

            // 3. sucesso
            registroImportService.marcarConcluido(
                    registro.getId(),
                    resultado.lidos(),
                    resultado.salvos(),
                    resultado.ignorados(),
                    resultado.erros()
            );
            arquivoImportacaoService.moverParaConcluido(registro.getNomeArquivo());

            log.info("[Scheduler] Concluído: {}", registro.getNomeArquivo());

        } catch (Exception e) {

            // 4. erro
            registroImportService.marcarErro(registro.getId(), e.getMessage());

            try {
                arquivoImportacaoService.moverParaErro(registro.getNomeArquivo());
            } catch (IOException ioException) {
                log.error("[Scheduler] Falha ao mover arquivo para pasta de erro: {}", registro.getNomeArquivo(), ioException);
            }

            log.error("[Scheduler] Erro ao processar {}", registro.getNomeArquivo(), e);
        }
    }
}