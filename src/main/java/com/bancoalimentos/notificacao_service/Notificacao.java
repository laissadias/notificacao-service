package com.bancoalimentos.notificacao_service;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"tipo", "doacao_id"}))
public class Notificacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private Long doacaoId;
    private String mensagem;
    private Instant criadaEm;

    public Notificacao() {
    }

    public Notificacao(String tipo, Long doacaoId, String mensagem, Instant criadaEm) {
        this.tipo = tipo;
        this.doacaoId = doacaoId;
        this.mensagem = mensagem;
        this.criadaEm = criadaEm;
    }

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public Long getDoacaoId() {
        return doacaoId;
    }

    public String getMensagem() {
        return mensagem;
    }

    public Instant getCriadaEm() {
        return criadaEm;
    }
}