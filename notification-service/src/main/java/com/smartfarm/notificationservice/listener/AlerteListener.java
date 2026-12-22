package com.smartfarm.notificationservice.listener;

import com.smartfarm.notificationservice.config.RabbitConfig;
import com.smartfarm.notificationservice.event.AlerteEvent;
import com.smartfarm.notificationservice.service.ServiceNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AlerteListener {

    private final ServiceNotification serviceNotification;

    // Appelée automatiquement à chaque message arrivant dans la queue
    @RabbitListener(queues = RabbitConfig.ALERTE_QUEUE)
    public void handleAlerte(AlerteEvent event) {
        System.out.println("Alerte reçue : capteur " + event.getReference()
                + " valeur " + event.getValeur() + " (" + event.getNiveau() + ")");
        serviceNotification.traiterAlerte(event);
    }
}