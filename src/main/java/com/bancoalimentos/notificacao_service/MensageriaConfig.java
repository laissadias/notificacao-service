package com.bancoalimentos.notificacao_service;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MensageriaConfig {

    public static final String EXCHANGE = "doacoes.eventos";
    public static final String FILA_NOTIFICACOES = "notificacoes";

    @Bean
    public TopicExchange exchangeDoacoes() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue filaNotificacoes() {
        return new Queue(FILA_NOTIFICACOES, true);
    }

    @Bean
    public Binding bindingNotificacoes(Queue filaNotificacoes, TopicExchange exchangeDoacoes) {
        return BindingBuilder.bind(filaNotificacoes).to(exchangeDoacoes).with("doacao.*");
    }

    @Bean
    public MessageConverter conversorJson() {
        return new JacksonJsonMessageConverter();
    }
}