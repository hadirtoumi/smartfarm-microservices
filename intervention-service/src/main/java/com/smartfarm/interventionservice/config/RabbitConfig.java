package com.smartfarm.interventionservice.config;

import com.smartfarm.interventionservice.event.AlerteEvent;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    public static final String SMARTFARM_EXCHANGE = "smartfarm.exchange";
    // Queue PROPRE à ce service : elle reçoit une copie de chaque alerte
    public static final String ALERTE_QUEUE = "alerte.intervention.queue";
    public static final String ROUTING_KEY_ALERTE = "mesure.alerte";

    @Bean
    public TopicExchange smartfarmExchange() {
        return new TopicExchange(SMARTFARM_EXCHANGE);
    }

    @Bean
    public Queue alerteQueue() {
        return QueueBuilder.durable(ALERTE_QUEUE).build();
    }

    // Même clé de routage que la queue de notification-service : l'exchange duplique le message
    @Bean
    public Binding alerteBinding(Queue alerteQueue, TopicExchange smartfarmExchange) {
        return BindingBuilder.bind(alerteQueue).to(smartfarmExchange).with(ROUTING_KEY_ALERTE);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("com.smartfarm.sensorservice.event");
        classMapper.setIdClassMapping(
                Map.of("com.smartfarm.sensorservice.event.AlerteEvent", AlerteEvent.class));
        converter.setClassMapper(classMapper);
        return converter;
    }
}