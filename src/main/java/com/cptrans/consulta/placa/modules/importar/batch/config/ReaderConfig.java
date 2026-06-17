package com.cptrans.consulta.placa.modules.importar.batch.config;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class ReaderConfig {

    @Bean
    @StepScope
    public FlatFileItemReader<String> singleReader(
            @Value("#{jobParameters['nomeArquivo']}") String nomeArquivo
    ) {

        String filePath =
                "./imports/processar/" + nomeArquivo;

        FlatFileItemReader<String> reader =
                new FlatFileItemReader<>();

        reader.setResource(
                new FileSystemResource(filePath)
        );

        reader.setLineMapper((line, lineNumber) -> line);

        reader.setLinesToSkip(0);

        return reader;
    }
}
