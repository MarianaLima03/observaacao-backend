package com.observaacao.observaacao.Controller;

import com.observaacao.observaacao.Enum.Categoria;
import com.observaacao.observaacao.Enum.Prioridade;
import com.observaacao.observaacao.Enum.StatusSolicitacao;
import com.observaacao.observaacao.Model.HistoricoStatusModel;
import com.observaacao.observaacao.Model.SolicitacaoModel;
import com.observaacao.observaacao.Service.SolicitacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/solicitacoes")
public class SolicitacaoController {

    @Autowired
    public SolicitacaoService solicitacaoService;

    @PostMapping
    public ResponseEntity<SolicitacaoModel> criarSolicitacao(@RequestBody SolicitacaoModel solicitacaoModel) {
        SolicitacaoModel salva = solicitacaoService.criarSolicitacao(solicitacaoModel);
        URI uri = URI.create("/solicitacoes/" + salva.getId());
        return ResponseEntity.created(uri).body(salva);
    }

    @GetMapping
    public ResponseEntity<List<SolicitacaoModel>> listarTodas() {
        List<SolicitacaoModel> lista = solicitacaoService.listarTodas();
        return ResponseEntity.ok().body(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitacaoModel> buscarPorId(@PathVariable Long id) {
        Optional<SolicitacaoModel> optional = solicitacaoService.buscarPorId(id);

        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<List<SolicitacaoModel>> buscarPorCpf(@PathVariable String cpf) {
        List<SolicitacaoModel> lista = solicitacaoService.buscarPorCpf(cpf);
        return ResponseEntity.ok().body(lista);
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<SolicitacaoModel>> listarPorCategoria(@PathVariable String categoria) {
        try {
            Categoria cat = Categoria.valueOf(categoria.toUpperCase());
            List<SolicitacaoModel> lista = solicitacaoService.listarPorCategoria(cat);
            return ResponseEntity.ok().body(lista);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/bairro/{bairro}")
    public ResponseEntity<List<SolicitacaoModel>> listarPorBairro(@PathVariable String bairro) {
        List<SolicitacaoModel> lista = solicitacaoService.listarPorBairro(bairro);
        return ResponseEntity.ok().body(lista);
    }

    @GetMapping("/prioridade/{prioridade}")
    public ResponseEntity<List<SolicitacaoModel>> listarPorPrioridade(@PathVariable String prioridade) {
        try {
            Prioridade prio = Prioridade.valueOf(prioridade.toUpperCase());
            List<SolicitacaoModel> lista = solicitacaoService.listarPorPrioridade(prio);
            return ResponseEntity.ok().body(lista);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<SolicitacaoModel> atualizarStatus(@PathVariable Long id,
                                                             @RequestBody Map<String, String> body) {
        String novoStatusStr = body.get("status");
        String comentario = body.get("comentario");
        String responsavel = body.get("responsavel");

        if (comentario == null || comentario.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            StatusSolicitacao novoStatus = StatusSolicitacao.valueOf(novoStatusStr.toUpperCase());
            Optional<SolicitacaoModel> optional = solicitacaoService.atualizarStatus(id, novoStatus, comentario, responsavel);

            if (optional.isPresent()) {
                return ResponseEntity.ok(optional.get());
            }

            return ResponseEntity.notFound().build();

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}/historico")
    public ResponseEntity<List<HistoricoStatusModel>> buscarHistorico(@PathVariable Long id) {
        List<HistoricoStatusModel> historico = solicitacaoService.buscarHistorico(id);
        return ResponseEntity.ok().body(historico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSolicitacao(@PathVariable Long id) {
        boolean removeu = solicitacaoService.deletarSolicitacao(id);

        if (removeu) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
