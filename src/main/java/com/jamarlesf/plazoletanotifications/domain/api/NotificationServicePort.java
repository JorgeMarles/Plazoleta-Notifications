package com.jamarlesf.plazoletanotifications.domain.api;

import com.jamarlesf.plazoletanotifications.domain.model.Notification;

public interface NotificationServicePort {
    void sendNotification(Notification notification);
}
