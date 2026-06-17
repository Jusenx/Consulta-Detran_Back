package com.cptrans.consulta.placa.modules.importar.service;

import com.cptrans.consulta.placa.modules.importar.enums.StatusImportacao;
import com.cptrans.consulta.placa.modules.importar.models.RegistroImportacao;
import com.cptrans.consulta.placa.modules.importar.repository.RegistroImportacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RegistroImportService {

    private final RegistroImportacaoRepository repository;

    public RegistroImportService(RegistroImportacaoRepository repository) {
        this.repository = repository;
    }

    public RegistroImportacao criar(String nomeArquivo){
        RegistroImportacao registro = new RegistroImportacao();

        registro.setNomeArquivo(nomeArquivo);
        registro.setStatus(StatusImportacao.PENDENTE);
        registro.setDataUpload(LocalDateTime.now());

        return repository.save(registro);
    }

    public List<RegistroImportacao> buscarPendentes() {

        return repository.findByStatus(
                StatusImportacao.PENDENTE
        );
    }

    public Optional<RegistroImportacao> buscarProximoPendente() {

        return repository
                .findFirstByStatusOrderByDataUploadAsc(
                        StatusImportacao.PENDENTE
                );
    }

    public Optional<RegistroImportacao> buscarPorId(Long id){

        return repository.findById(id);
    }

    public void marcarProcessando(Long id){

        RegistroImportacao registro = buscarRegistro(id);

        registro.setStatus(
                StatusImportacao.PROCESSANDO
        );
        registro.setDataInicioProcessamento(
                LocalDateTime.now()
        );
        repository.save(registro);
    }

    public void marcarConcluido(
            Long id,
            long lidos,
            long salvos,
            long ignorados,
            long erros) {

        RegistroImportacao registro = buscarRegistro(id);

        registro.setStatus(StatusImportacao.CONCLUIDO);
        registro.setDataFimProcessamento(LocalDateTime.now());
        registro.setRegistrosLidos(lidos);
        registro.setRegistrosSalvos(salvos);
        registro.setRegistrosIgnorados(ignorados);
        registro.setRegistrosErro(erros);

        repository.save(registro);
    }

    public void marcarErro(
            Long id,
            String mensagemErro) {

        RegistroImportacao registro = buscarRegistro(id);

        registro.setStatus(StatusImportacao.ERRO);
        registro.setDataFimProcessamento(LocalDateTime.now());
        registro.setMensagemErro(mensagemErro);

        repository.save(registro);
    }

    private RegistroImportacao buscarRegistro(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Registro não encontrado: "
                                        + id
                        ));
    }
}
