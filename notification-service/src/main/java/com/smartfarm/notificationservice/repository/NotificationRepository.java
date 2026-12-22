package com.smartfarm.notificationservice.repository;

import com.smartfarm.notificationservice.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    List<Notification> findByLueFalseOrderByDateEnvoiDesc();
}