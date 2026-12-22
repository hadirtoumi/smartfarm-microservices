package com.smartfarm.sensorservice.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String SMARTFARM_EXCHANGE = "smartfarm.exchange";
    public static final String ROUTING_KEY_ALERTE = "mesure.alerte";

    // Déclaré aussi côté producteur : la création est idempotente et évite
    // une erreur si sensor-service démarre avant notification-service
    @Bean
    public TopicExchange smartfarmExchange() {
        return new TopicExchange(SMARTFARM_EXCHANGE);
    }

    // Sérialise l'AlerteEvent en JSON dans le message
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter("com.smartfarm.sensorservice.event");
    }
}