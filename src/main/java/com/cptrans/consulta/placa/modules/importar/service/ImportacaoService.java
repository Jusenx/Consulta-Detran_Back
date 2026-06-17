package com.cptrans.consulta.placa.modules.importar.service;

import com.cptrans.consulta.placa.modules.importar.batch.scheduler.ImportacaoScheduler;
import com.cptrans.consulta.placa.modules.importar.dto.ImportResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ImportacaoService {

    private final ArquivoImportacaoService arquivoImportService;
    private final RegistroImportService registroImportService;
    private final ImportacaoScheduler scheduler;

    public ImportacaoService(ArquivoImportacaoService arquivoImportService, RegistroImportService registroImportService, ImportacaoScheduler scheduler) {
        this.arquivoImportService = arquivoImportService;
        this.registroImportService = registroImportService;
        this.scheduler = scheduler;
    }

    public ImportResponse importarArquivo(MultipartFile file) {
        try {
            arquivoImportService.salvar(file);
            registroImportService.criar(file.getOriginalFilename());
            scheduler.notificarNovoPendente();
            return new ImportResponse("PENDENTE", "Arquivo recebido com sucesso.");
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar o arquivo: "+ e.getMessage(), e);
        }
    }
}