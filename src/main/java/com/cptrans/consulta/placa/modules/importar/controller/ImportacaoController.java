package com.cptrans.consulta.placa.modules.importar.controller;

import com.cptrans.consulta.placa.modules.importar.service.ImportacaoService;
import com.cptrans.consulta.placa.modules.importar.dto.ImportResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin/veiculos/import")
public class ImportacaoController {

    private final ImportacaoService ImportService;

    public ImportacaoController(ImportacaoService ImportService) {
        this.ImportService = ImportService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ImportResponse> importar(
            @RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok(
                ImportService.importarArquivo(file)
        );
    }
}