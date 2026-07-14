package com.jamarlesf.plazoletanotifications.domain.model;

public class OrderReadyNotification extends Notification {
    
    private String pin;

    public OrderReadyNotification(String phoneNumber, String pin) {
        super(phoneNumber, buildMessage(pin));
        this.pin = pin;
    }

    private static String buildMessage(String pin) {
        return "Su orden está lista, reclamela con el pin " + pin;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}
