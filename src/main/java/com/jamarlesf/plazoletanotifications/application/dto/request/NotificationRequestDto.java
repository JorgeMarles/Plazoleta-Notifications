package com.jamarlesf.plazoletanotifications.application.dto.request;

import com.jamarlesf.plazoletanotifications.domain.model.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NotificationRequestDto {

    @NotNull(message = "El tipo de notificación es obligatorio")
    private NotificationType type;

    @NotBlank(message = "El número de teléfono es obligatorio")
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "El número de teléfono debe tener un formato válido (e.g. +123456789)")
    private String phone;

    @NotBlank(message = "El pin es obligatorio")
    private String pin;

}
