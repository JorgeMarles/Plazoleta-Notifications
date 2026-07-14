package com.jamarlesf.plazoletanotifications.domain.spi;

public interface SmsPort {
    void sendSms(String phoneNumber, String message);
}
