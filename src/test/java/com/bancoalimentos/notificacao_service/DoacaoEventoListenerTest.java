package com.bancoalimentos.notificacao_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DoacaoEventoListenerTest {

    @Mock
    private NotificacaoRepository repository;

    @InjectMocks
    private DoacaoEventoListener listener;

    @Test
    void eventoNovoGeraNotificacao() {
        DoacaoEvento evento = new DoacaoEvento("CRIADA", 1L, "Arroz", "Maria", "DISPONIVEL", "2026-12-01T20:00:00Z");
        when(repository.existsByTipoAndDoacaoId("CRIADA", 1L)).thenReturn(false);

        listener.receber(evento);

        ArgumentCaptor<Notificacao> captor = ArgumentCaptor.forClass(Notificacao.class);
        verify(repository).save(captor.capture());
        assertEquals("CRIADA", captor.getValue().getTipo());
        assertEquals(1L, captor.getValue().getDoacaoId());
        assertEquals("Nova doação disponível: Arroz, de Maria.", captor.getValue().getMensagem());
    }

    @Test
    void eventoRepetidoEhIgnorado() {
        DoacaoEvento evento = new DoacaoEvento("CRIADA", 1L, "Arroz", "Maria", "DISPONIVEL", "2026-12-01T20:00:00Z");
        when(repository.existsByTipoAndDoacaoId("CRIADA", 1L)).thenReturn(true);

        listener.receber(evento);

        verify(repository, never()).save(any());
    }

    @Test
    void eventoReservadaGeraMensagemDeReserva() {
        DoacaoEvento evento = new DoacaoEvento("RESERVADA", 2L, "Feijão", "João", "RESERVADA", "2026-12-01T20:05:00Z");
        when(repository.existsByTipoAndDoacaoId("RESERVADA", 2L)).thenReturn(false);

        listener.receber(evento);

        ArgumentCaptor<Notificacao> captor = ArgumentCaptor.forClass(Notificacao.class);
        verify(repository).save(captor.capture());
        assertEquals("A doação de Feijão foi reservada.", captor.getValue().getMensagem());
    }

    @Test
    void eventoEntregueGeraMensagemDeEntrega() {
        DoacaoEvento evento = new DoacaoEvento("ENTREGUE", 3L, "Leite", "Ana", "ENTREGUE", "2026-12-01T20:10:00Z");
        when(repository.existsByTipoAndDoacaoId("ENTREGUE", 3L)).thenReturn(false);

        listener.receber(evento);

        ArgumentCaptor<Notificacao> captor = ArgumentCaptor.forClass(Notificacao.class);
        verify(repository).save(captor.capture());
        assertEquals("A doação de Leite foi entregue.", captor.getValue().getMensagem());
    }
}