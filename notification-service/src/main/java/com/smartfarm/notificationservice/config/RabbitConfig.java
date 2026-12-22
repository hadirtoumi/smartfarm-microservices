package com.smartfarm.notificationservice.config;

import com.smartfarm.notificationservice.event.AlerteEvent;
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
    public static final String ALERTE_QUEUE = "alerte.notification.queue";
    public static final String ROUTING_KEY_ALERTE = "mesure.alerte";

    @Bean
    public TopicExchange smartfarmExchange() {
        return new TopicExchange(SMARTFARM_EXCHANGE);
    }

    // Queue durable : les messages survivent à un redémarrage du broker
    @Bean
    public Queue alerteQueue() {
        return QueueBuilder.durable(ALERTE_QUEUE).build();
    }

    // Règle de routage : les messages portant la clé "mesure.alerte" vont dans la queue
    @Bean
    public Binding alerteBinding(Queue alerteQueue, TopicExchange smartfarmExchange) {
        return BindingBuilder.bind(alerteQueue).to(smartfarmExchange).with(ROUTING_KEY_ALERTE);
    }

    // Reconstruit un AlerteEvent local à partir du JSON. Le producteur indique le nom
    // de SA classe : on le relie à la classe équivalente de ce service.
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