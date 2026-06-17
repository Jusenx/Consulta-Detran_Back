package com.cptrans.consulta.placa.modules.importar.repository;

import com.cptrans.consulta.placa.modules.importar.enums.StatusImportacao;
import com.cptrans.consulta.placa.modules.importar.models.RegistroImportacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RegistroImportacaoRepository extends JpaRepository<RegistroImportacao, Long> {
    Page<RegistroImportacao> findByStatus(
            StatusImportacao status,
            Pageable pageable
    );
    Optional<RegistroImportacao> findFirstByStatusOrderByDataUploadAsc(StatusImportacao status);
}
