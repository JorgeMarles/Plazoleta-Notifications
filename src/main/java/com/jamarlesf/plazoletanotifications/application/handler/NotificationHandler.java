package com.jamarlesf.plazoletanotifications.application.handler;

import com.jamarlesf.plazoletanotifications.application.dto.request.NotificationRequestDto;

public interface NotificationHandler {
    void sendNotification(NotificationRequestDto requestDto);
}
