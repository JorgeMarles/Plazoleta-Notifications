package com.jamarlesf.plazoletanotifications.domain.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public abstract class Notification {
    private String phoneNumber;
    private String message;

    protected Notification(String phoneNumber, String message) {
        this.phoneNumber = phoneNumber;
        this.message = message;
    }

}
