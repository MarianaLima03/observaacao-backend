package com.observaacao.observaacao.Service;

import com.observaacao.observaacao.Enum.Categoria;
import com.observaacao.observaacao.Enum.Prioridade;
import com.observaacao.observaacao.Enum.StatusSolicitacao;
import com.observaacao.observaacao.Model.HistoricoStatusModel;
import com.observaacao.observaacao.Model.SolicitacaoModel;
import com.observaacao.observaacao.Repository.HistoricoStatusRepository;
import com.observaacao.observaacao.Repository.SolicitacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SolicitacaoService {

    @Autowired
    public SolicitacaoRepository solicitacaoRepository;

    @Autowired
    public HistoricoStatusRepository historicoStatusRepository;

    public SolicitacaoModel criarSolicitacao(SolicitacaoModel solicitacaoModel) {

        if (solicitacaoModel.isAnonima()) {
            solicitacaoModel.setNomeCidadao(null);
            solicitacaoModel.setCpfCidadao(null);
        }

        if (solicitacaoModel.getPrioridade() == Prioridade.ALTA) {
            solicitacaoModel.setPrazo(2);
        } else if (solicitacaoModel.getPrioridade() == Prioridade.MEDIA) {
            solicitacaoModel.setPrazo(5);
        } else {
            solicitacaoModel.setPrazo(10);
        }

        solicitacaoModel.setStatusAtual(StatusSolicitacao.ABERTO);
        solicitacaoModel.setDataCriacao(LocalDateTime.now());

        SolicitacaoModel salva = solicitacaoRepository.save(solicitacaoModel);

        HistoricoStatusModel historico = new HistoricoStatusModel();
        historico.setSolicitacaoId(salva.getId());
        historico.setStatus(StatusSolicitacao.ABERTO);
        historico.setComentario("Solicitacao criada");
        historico.setResponsavel("Sistema");
        historico.setDataHora(LocalDateTime.now());
        historicoStatusRepository.save(historico);

        return salva;
    }

    public List<SolicitacaoModel> listarTodas() {
        return solicitacaoRepository.findAll();
    }

    public Optional<SolicitacaoModel> buscarPorId(Long id) {
        return solicitacaoRepository.findById(id);
    }

    public List<SolicitacaoModel> buscarPorCpf(String cpf) {
        return solicitacaoRepository.findByCpfCidadaoAndAnonimaFalse(cpf);
    }

    public List<SolicitacaoModel> listarPorCategoria(Categoria categoria) {
        return solicitacaoRepository.findByCategoria(categoria);
    }

    public List<SolicitacaoModel> listarPorBairro(String bairro) {
        return solicitacaoRepository.findByLocalizacaoIgnoreCase(bairro);
    }

    public List<SolicitacaoModel> listarPorPrioridade(Prioridade prioridade) {
        return solicitacaoRepository.findByPrioridade(prioridade);
    }

    public Optional<SolicitacaoModel> atualizarStatus(Long id, StatusSolicitacao novoStatus,
                                                       String comentario, String responsavel) {
        Optional<SolicitacaoModel> optional = solicitacaoRepository.findById(id);

        if (optional.isEmpty()) {
            return Optional.empty();
        }

        SolicitacaoModel solicitacao = optional.get();
        solicitacao.setStatusAtual(novoStatus);
        solicitacaoRepository.save(solicitacao);

        HistoricoStatusModel historico = new HistoricoStatusModel();
        historico.setSolicitacaoId(id);
        historico.setStatus(novoStatus);
        historico.setComentario(comentario);
        historico.setResponsavel(responsavel);
        historico.setDataHora(LocalDateTime.now());
        historicoStatusRepository.save(historico);

        return Optional.of(solicitacao);
    }

    public List<HistoricoStatusModel> buscarHistorico(Long id) {
        return historicoStatusRepository.findBySolicitacaoIdOrderByDataHoraAsc(id);
    }

    public boolean deletarSolicitacao(Long id) {
        Optional<SolicitacaoModel> optional = solicitacaoRepository.findById(id);

        if (optional.isEmpty()) {
            return false;
        }

        solicitacaoRepository.deleteById(id);
        return true;
    }
}
