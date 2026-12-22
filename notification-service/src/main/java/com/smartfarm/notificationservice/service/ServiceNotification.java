package com.smartfarm.notificationservice.service;

import com.smartfarm.notificationservice.entities.Notification;
import com.smartfarm.notificationservice.event.AlerteEvent;
import com.smartfarm.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServiceNotification {

    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;

    @Value("${smartfarm.notification.destinataire}")
    private String destinataire;
    @Value("${smartfarm.notification.expediteur}")
    private String expediteur;

    // Enregistre la notification en base, puis envoie l'email
    public Notification traiterAlerte(AlerteEvent e) {
        String sujet = "[SmartFarm] Alerte " + e.getTypeCapteur() + " - parcelle " + e.getParcelleId();
        String message = String.format(
                "Le capteur %s (%s) a mesuré %.1f le %s.%nPlage autorisée : %.1f à %.1f.%nNiveau : %s.%nParcelle concernée : %d.",
                e.getReference(), e.getTypeCapteur(), e.getValeur(), e.getDateMesure(),
                e.getSeuilMin(), e.getSeuilMax(), e.getNiveau(), e.getParcelleId());

        Notification n = new Notification(null, destinataire, sujet, message,
                LocalDateTime.now(), e.getParcelleId(), "ENVOYEE", false);
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setFrom(expediteur);
            mail.setTo(destinataire);
            mail.setSubject(sujet);
            mail.setText(message);
            mailSender.send(mail);
        } catch (Exception ex) {
            n.setStatut("ECHEC");
            // Affiche l'exception complète avec sa cause racine
            System.err.println("Échec d'envoi de l'email : " + ex);
            if (ex.getCause() != null)
                System.err.println("Cause : " + ex.getCause());
        }
        return notificationRepository.save(n);
    }
}