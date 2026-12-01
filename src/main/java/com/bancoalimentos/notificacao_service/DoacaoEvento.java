package com.bancoalimentos.notificacao_service;

public record DoacaoEvento(
        String tipo,
        Long doacaoId,
        String alimento,
        String nomeDoador,
        String status,
        String ocorridoEm) {
}