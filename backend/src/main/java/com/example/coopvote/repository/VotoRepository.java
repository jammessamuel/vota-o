package com.example.coopvote.repository;

import com.example.coopvote.entity.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    Optional<Voto> findByPautaIdAndAssociadoId(Long pautaId, String associadoId);
    long countByPautaIdAndOpcao(Long pautaId, String opcao);
    List<Voto> findByPautaId(Long pautaId);
}
