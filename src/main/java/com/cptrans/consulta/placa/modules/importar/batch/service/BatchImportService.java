package com.cptrans.consulta.placa.modules.importar.batch.service;

import com.cptrans.consulta.placa.modules.importar.batch.support.ImportacaoContadores;
import com.cptrans.consulta.placa.modules.importar.dto.ResultadoImportacao;
import com.cptrans.consulta.placa.modules.importar.models.RegistroImportacao;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

@Service
public class BatchImportService {

    private final JobLauncher jobLauncher;
    private final Job importVeiculoJob;
    private final ImportacaoContadores contadores;

    public BatchImportService(
            JobLauncher jobLauncher,
            Job importVeiculoJob,
            ImportacaoContadores contadores) {
        this.jobLauncher = jobLauncher;
        this.importVeiculoJob = importVeiculoJob;
        this.contadores = contadores;
    }

    public ResultadoImportacao executar(RegistroImportacao registro) throws Exception {

        contadores.resetar();

        JobParameters params = new JobParametersBuilder()
                .addLong("registroId", registro.getId())
                .addString("nomeArquivo", registro.getNomeArquivo())
                .addString("origem", "scheduler")
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        JobExecution execution = jobLauncher.run(importVeiculoJob, params);

        return mapearResultado(execution);
    }

    private ResultadoImportacao mapearResultado(JobExecution execution) {
        long lidos = 0;
        long erros = 0;

        for (var step : execution.getStepExecutions()) {
            lidos += step.getReadCount();
            erros += step.getSkipCount();
        }

        return new ResultadoImportacao(
                lidos,
                contadores.getSalvos(),
                contadores.getIgnorados(),
                erros,
                execution.getStatus().toString()
        );
    }
}