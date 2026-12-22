package com.smartfarm.interventionservice.listener;

import com.smartfarm.interventionservice.config.RabbitConfig;
import com.smartfarm.interventionservice.event.AlerteEvent;
import com.smartfarm.interventionservice.service.IServiceIntervention;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class AlerteListener {
    IServiceIntervention serviceIntervention;

    @RabbitListener(queues = RabbitConfig.ALERTE_QUEUE)
    public void handleAlerte(AlerteEvent event) {
        System.out.println("Intervention proposée pour l'alerte du capteur " + event.getReference());
        serviceIntervention.creerDepuisAlerte(event);
    }
}