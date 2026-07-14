package com.jamarlesf.plazoletanotifications.application.handler.impl;

import com.jamarlesf.plazoletanotifications.application.dto.request.NotificationRequestDto;
import com.jamarlesf.plazoletanotifications.application.handler.NotificationHandler;
import com.jamarlesf.plazoletanotifications.domain.api.NotificationServicePort;
import com.jamarlesf.plazoletanotifications.domain.model.Notification;
import com.jamarlesf.plazoletanotifications.domain.model.NotificationType;
import com.jamarlesf.plazoletanotifications.domain.model.OrderReadyNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationHandlerImpl implements NotificationHandler {

    private final NotificationServicePort notificationServicePort;

    @Override
    public void sendNotification(NotificationRequestDto requestDto) {
        Notification notification = null;

        if (NotificationType.ORDER_READY.equals(requestDto.getNotificationType())) {
            notification = new OrderReadyNotification(requestDto.getPhoneNumber(), requestDto.getPin());
        }

        if (notification == null) {
            throw new IllegalArgumentException("Tipo de notificación no soportado o inválido");
        }

        notificationServicePort.sendNotification(notification);
    }
}
