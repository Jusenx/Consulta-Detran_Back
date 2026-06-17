package com.cptrans.consulta.placa.modules.veiculos.controller;

import com.cptrans.consulta.placa.modules.veiculos.dto.VeiculoDTO;
import com.cptrans.consulta.placa.modules.veiculos.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Veículos", description = "Consulta de veículos por placa ou renavam")
@RestController
@RequestMapping("/veiculos")
public class VeiculoController {
    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @Operation(summary = "Buscar por placa", description = "Retorna os dados completos do veículo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Veículo encontrado"),
            @ApiResponse(responseCode = "404", description = "Veículo não encontrado"),
            @ApiResponse(responseCode = "403", description = "Token inválido ou ausente")
    })
    @GetMapping("/placa/{placa}")
    public ResponseEntity<VeiculoDTO> porPlaca(@PathVariable String placa) {
        return ResponseEntity.ok(service.buscarPorPlaca(placa));
    }

    @Operation(summary = "Buscar por renavam", description = "Retorna os dados completos do veículo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Veículo encontrado"),
            @ApiResponse(responseCode = "404", description = "Veículo não encontrado"),
            @ApiResponse(responseCode = "403", description = "Token inválido ou ausente")
    })
    @GetMapping("/renavam/{renavam}")
    public ResponseEntity<VeiculoDTO> porRenavam(@PathVariable String renavam) {
        return ResponseEntity.ok(service.buscarPorRenavam(renavam));
    }
}
