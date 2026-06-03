package com.observaacao.observaacao.Repository;

import com.observaacao.observaacao.Enum.Categoria;
import com.observaacao.observaacao.Enum.Prioridade;
import com.observaacao.observaacao.Model.SolicitacaoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitacaoRepository extends JpaRepository<SolicitacaoModel, Long> {

    List<SolicitacaoModel> findByCpfCidadaoAndAnonimaFalse(String cpfCidadao);

    List<SolicitacaoModel> findByCategoria(Categoria categoria);

    List<SolicitacaoModel> findByLocalizacaoIgnoreCase(String localizacao);

    List<SolicitacaoModel> findByPrioridade(Prioridade prioridade);
}
