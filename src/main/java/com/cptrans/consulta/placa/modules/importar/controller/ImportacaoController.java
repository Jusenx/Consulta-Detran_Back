package com.cptrans.consulta.placa.modules.importar.controller;

import com.cptrans.consulta.placa.modules.importar.enums.StatusImportacao;
import com.cptrans.consulta.placa.modules.importar.service.ImportacaoService;
import com.cptrans.consulta.placa.modules.importar.dto.ImportResponse;

import com.cptrans.consulta.placa.modules.importar.service.RegistroImportService;
import com.cptrans.consulta.placa.shared.dto.PageResponseDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin/veiculos/import")
public class ImportacaoController {

    private final ImportacaoService ImportService;
    private final RegistroImportService registroImportService;

    public ImportacaoController(ImportacaoService importService, RegistroImportService registroImportService) {
        ImportService = importService;
        this.registroImportService = registroImportService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ImportResponse> importar(
            @RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok(
                ImportService.importarArquivo(file)
        );
    }

    @GetMapping("/registros")
    public ResponseEntity<PageResponseDTO> buscarRegistros(
            @RequestParam(required = false) StatusImportacao status,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho) {

        Pageable pageable = PageRequest.of(pagina, tamanho);

        return ResponseEntity.ok(
                registroImportService.buscarRegistros(status, pageable)
        );
    }
}