package com.jamarlesf.plazoletanotifications.infrastructure.input.rest;

import com.jamarlesf.plazoletanotifications.application.dto.request.NotificationRequestDto;
import com.jamarlesf.plazoletanotifications.application.handler.NotificationHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Tag(name = "Notificaciones", description = "Endpoints para enviar notificaciones")
public class NotificationController {

    private final NotificationHandler notificationHandler;

    @Operation(summary = "Enviar notificación")
    @PostMapping("/send")
    @PreAuthorize("hasAuthority('EMPLEADO')")
    public ResponseEntity<Void> sendNotification(@Valid @RequestBody NotificationRequestDto notificationRequestDto) {
        notificationHandler.sendNotification(notificationRequestDto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
