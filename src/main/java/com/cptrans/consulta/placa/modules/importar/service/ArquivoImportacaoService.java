package com.cptrans.consulta.placa.modules.importar.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;


@Service
public class ArquivoImportacaoService {

    @Value("${veiculo.import.processar-dir:./imports/processar}")
    private String processarDir;

    @Value("${veiculo.import.concluido-dir:./imports/concluido}")
    private String concluidoDir;

    @Value("${veiculo.import.erro-dir:./imports/erro}")
    private String erroDir;

    public void salvar(MultipartFile file) throws IOException {
        validar(file);

        Path dir = Path.of(processarDir);
        Files.createDirectories(dir);

        Path destino = dir.resolve(file.getOriginalFilename());
        file.transferTo(destino);
    }

    public void moverParaConcluido(String nomeArquivo) throws IOException {
        mover(nomeArquivo, concluidoDir);
    }

    public void moverParaErro(String nomeArquivo) throws IOException {
        mover(nomeArquivo, erroDir);
    }

    private void mover(String nomeArquivo, String destDir) throws IOException {
        Path origem = Path.of(processarDir).resolve(nomeArquivo);
        Path destino = Path.of(destDir);

        Files.createDirectories(destino);
        Files.move(origem, destino.resolve(nomeArquivo), StandardCopyOption.REPLACE_EXISTING);
    }

    private void validar(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Arquivo vazio.");
        }

        String nome = file.getOriginalFilename();
        if (nome == null || !nome.toLowerCase().endsWith(".txt")) {
            throw new IllegalArgumentException("Apenas arquivos .txt são aceitos.");
        }
    }
}