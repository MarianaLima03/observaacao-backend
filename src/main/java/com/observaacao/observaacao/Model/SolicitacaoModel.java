package com.observaacao.observaacao.Model;

import com.observaacao.observaacao.Enum.Categoria;
import com.observaacao.observaacao.Enum.Prioridade;
import com.observaacao.observaacao.Enum.StatusSolicitacao;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_solicitacao")
public class SolicitacaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOME_CIDADAO")
    private String nomeCidadao;

    @Column(name = "CPF_CIDADAO")
    private String cpfCidadao;

    @Enumerated(EnumType.STRING)
    @Column(name = "CATEGORIA", nullable = false)
    private Categoria categoria;

    @Column(name = "DESCRICAO", nullable = false, length = 500)
    private String descricao;

    @Column(name = "LOCALIZACAO", nullable = false)
    private String localizacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "PRIORIDADE", nullable = false)
    private Prioridade prioridade;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private StatusSolicitacao statusAtual;

    @Column(name = "PRAZO_DIAS")
    private int prazo;

    @Column(name = "ANONIMA")
    private boolean anonima;

    @Column(name = "DATA_CRIACAO")
    private LocalDateTime dataCriacao;

    public SolicitacaoModel() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeCidadao() { return nomeCidadao; }
    public void setNomeCidadao(String nomeCidadao) { this.nomeCidadao = nomeCidadao; }

    public String getCpfCidadao() { return cpfCidadao; }
    public void setCpfCidadao(String cpfCidadao) { this.cpfCidadao = cpfCidadao; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public Prioridade getPrioridade() { return prioridade; }
    public void setPrioridade(Prioridade prioridade) { this.prioridade = prioridade; }

    public StatusSolicitacao getStatusAtual() { return statusAtual; }
    public void setStatusAtual(StatusSolicitacao statusAtual) { this.statusAtual = statusAtual; }

    public int getPrazo() { return prazo; }
    public void setPrazo(int prazo) { this.prazo = prazo; }

    public boolean isAnonima() { return anonima; }
    public void setAnonima(boolean anonima) { this.anonima = anonima; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}
