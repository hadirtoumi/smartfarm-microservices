package com.smartfarm.notificationservice.controller;

import com.smartfarm.notificationservice.entities.Notification;
import com.smartfarm.notificationservice.repository.NotificationRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/notification/")
@AllArgsConstructor
public class NotificationRestController {
    NotificationRepository notificationRepository;

    @GetMapping
    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }

    @GetMapping("non-lues")
    public List<Notification> nonLues() {
        return notificationRepository.findByLueFalseOrderByDateEnvoiDesc();
    }

    @PutMapping("{id}/lue")
    public Notification marquerLue(@PathVariable Integer id) {
        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification introuvable"));
        n.setLue(true);
        return notificationRepository.save(n);
    }
}