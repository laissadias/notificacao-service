package com.bancoalimentos.notificacao_service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {

    boolean existsByTipoAndDoacaoId(String tipo, Long doacaoId);

    List<Notificacao> findAllByOrderByCriadaEmDesc();
}
