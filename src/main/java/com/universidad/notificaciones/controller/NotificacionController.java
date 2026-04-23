package com.universidad.notificaciones.controller;

import com.universidad.notificaciones.dto.NotificacionRequest;
import com.universidad.notificaciones.model.Notificacion;
import com.universidad.notificaciones.service.NotificacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    @PostMapping("/enviar")
    public ResponseEntity<Notificacion> enviar(@RequestBody NotificacionRequest request) {
        Notificacion enviada = notificacionService.enviarNotificacion(request);
        return ResponseEntity.ok(enviada);
    }
}
