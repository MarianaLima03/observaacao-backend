package com.observaacao.observaacao.Repository;

import com.observaacao.observaacao.Model.HistoricoStatusModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoStatusRepository extends JpaRepository<HistoricoStatusModel, Long> {

    // Buscar histórico de uma solicitação específica
    List<HistoricoStatusModel> findBySolicitacaoIdOrderByDataHoraAsc(Long solicitacaoId);

}
