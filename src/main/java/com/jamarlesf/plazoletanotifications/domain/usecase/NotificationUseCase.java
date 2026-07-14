package com.jamarlesf.plazoletanotifications.domain.usecase;

import com.jamarlesf.plazoletanotifications.domain.api.NotificationServicePort;
import com.jamarlesf.plazoletanotifications.domain.model.Notification;
import com.jamarlesf.plazoletanotifications.domain.spi.SmsPort;

public class NotificationUseCase implements NotificationServicePort {

    private final SmsPort smsPort;

    public NotificationUseCase(SmsPort smsPort) {
        this.smsPort = smsPort;
    }

    @Override
    public void sendNotification(Notification notification) {
        smsPort.sendSms(notification.getPhoneNumber(), notification.getMessage());
    }
}
