package com.cptrans.consulta.placa.modules.importar.batch.config;

import com.cptrans.consulta.placa.modules.veiculos.models.Veiculo;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class JobConfig {

    private static final int CHUNK_SIZE = 1000;

    @Bean
    public Step stepVeiculos(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            FlatFileItemReader<String> singleReader,
            ItemProcessor<String, Veiculo> processor,
            ItemWriter<Veiculo> writer
    ) {
        return new StepBuilder("step-veiculos", jobRepository)
                .<String, Veiculo>chunk(CHUNK_SIZE, transactionManager)
                .reader(singleReader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skip(Exception.class)
                .skipLimit(100)
                .build();
    }

    @Bean
    public Job importVeiculoJob(
            JobRepository jobRepository,
            Step stepVeiculos
    ) {
        return new JobBuilder("job-veiculos", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(stepVeiculos)
                .build();
    }
}