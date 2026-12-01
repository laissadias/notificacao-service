package com.bancoalimentos.notificacao_service;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DoacaoEventoListener {

    private static final Logger log = LoggerFactory.getLogger(DoacaoEventoListener.class);

    private final NotificacaoRepository repository;

    public DoacaoEventoListener(NotificacaoRepository repository) {
        this.repository = repository;
    }

    @RabbitListener(queues = MensageriaConfig.FILA_NOTIFICACOES)
    public void receber(DoacaoEvento evento) {
        if (repository.existsByTipoAndDoacaoId(evento.tipo(), evento.doacaoId())) {
            log.info("Evento repetido ignorado: {} (doação {})", evento.tipo(), evento.doacaoId());
            return;
        }

        Notificacao notificacao = new Notificacao(
                evento.tipo(),
                evento.doacaoId(),
                montarMensagem(evento),
                Instant.now());
        repository.save(notificacao);

        log.info("Notificação registrada: {}", notificacao.getMensagem());
    }

    private String montarMensagem(DoacaoEvento evento) {
        return switch (evento.tipo()) {
            case "CRIADA" -> "Nova doação disponível: " + evento.alimento() + ", de " + evento.nomeDoador() + ".";
            case "RESERVADA" -> "A doação de " + evento.alimento() + " foi reservada.";
            case "ENTREGUE" -> "A doação de " + evento.alimento() + " foi entregue.";
            default -> "Evento " + evento.tipo() + " da doação " + evento.doacaoId() + ".";
        };
    }
}