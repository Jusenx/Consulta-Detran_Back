package com.cptrans.consulta.placa.modules.importar.models;

import com.cptrans.consulta.placa.modules.importar.enums.StatusImportacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "registro_importacao")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroImportacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nomeArquivo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusImportacao status;

    private LocalDateTime dataUpload;

    private LocalDateTime dataInicioProcessamento;

    private LocalDateTime dataFimProcessamento;

    private Long registrosLidos;

    private Long registrosSalvos;

    private Long registrosIgnorados;

    private Long registrosErro;

    @Column(length = 2000)
    private String mensagemErro;
}