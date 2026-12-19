package com.balance.model.service.impl;

import com.balance.model.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

interface NotificationRepository extends JpaRepository<Notification, Long> {
}
