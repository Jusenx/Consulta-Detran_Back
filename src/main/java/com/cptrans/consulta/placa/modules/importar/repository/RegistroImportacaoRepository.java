package com.cptrans.consulta.placa.modules.importar.repository;

import com.cptrans.consulta.placa.modules.importar.enums.StatusImportacao;
import com.cptrans.consulta.placa.modules.importar.models.RegistroImportacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistroImportacaoRepository extends JpaRepository<RegistroImportacao, Long> {
    List<RegistroImportacao>findByStatus(StatusImportacao staus);
    Optional<RegistroImportacao> findFirstByStatusOrderByDataUploadAsc(StatusImportacao status);
}
