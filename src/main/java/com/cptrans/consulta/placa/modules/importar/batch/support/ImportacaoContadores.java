package com.cptrans.consulta.placa.modules.importar.batch.support;

import org.springframework.stereotype.Component;

@Component
public class ImportacaoContadores {

    private long inseridos = 0;
    private long atualizados = 0;
    private long ignorados = 0;

    public void incrementarInseridos() { inseridos++; }
    public void incrementarAtualizados() { atualizados++; }
    public void incrementarIgnorados() { ignorados++; }

    public long getSalvos() { return inseridos + atualizados; }
    public long getIgnorados() { return ignorados; }

    public void resetar() {
        inseridos = 0;
        atualizados = 0;
        ignorados = 0;
    }
}
