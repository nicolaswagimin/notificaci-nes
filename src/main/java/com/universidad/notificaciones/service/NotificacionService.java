package com.universidad.notificaciones.service;

import com.universidad.notificaciones.dto.NotificacionRequest;
import com.universidad.notificaciones.model.*;
import com.universidad.notificaciones.repository.NotificacionRepository;
import com.universidad.notificaciones.repository.UsuarioRepository;
import com.universidad.notificaciones.service.strategy.NotificacionStrategy;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final List<NotificacionStrategy> estrategias;

    public NotificacionService(NotificacionRepository notificacionRepository, 
                               UsuarioRepository usuarioRepository, 
                               List<NotificacionStrategy> estrategias) {
        this.notificacionRepository = notificacionRepository;
        this.usuarioRepository = usuarioRepository;
        this.estrategias = estrategias;
    }

    public Notificacion enviarNotificacion(NotificacionRequest request) {
        Usuario usuario = usuarioRepository.findByIdentificacion(request.getIdentificacionUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Notificacion notificacion = crearEntidadNotificacion(request, usuario);
        notificacion.setFechaEnvio(LocalDateTime.now());
        notificacion.setEstado(EstadoNotificacion.PENDIENTE);

        NotificacionStrategy estrategia = estrategias.stream()
                .filter(s -> s.soportaCanal(request.getCanal()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Canal no soportado"));

        estrategia.enviar(notificacion);
        return notificacionRepository.save(notificacion);
    }

    private Notificacion crearEntidadNotificacion(NotificacionRequest request, Usuario usuario) {
        Notificacion notificacion;
        switch (request.getCanal()) {
            case EMAIL:
                NotificacionEmail email = new NotificacionEmail();
                email.setEmailDestino(usuario.getEmail());
                email.setAsunto(request.getAsuntoEmail());
                notificacion = email;
                break;
            case SMS:
                NotificacionSMS sms = new NotificacionSMS();
                sms.setNumeroTelefono(usuario.getNumeroCelular());
                notificacion = sms;
                break;
            case APP_MOVIL:
                NotificacionPush push = new NotificacionPush();
                push.setTokenDispositivo(usuario.getTokenAppMovil());
                notificacion = push;
                break;
            default:
                throw new RuntimeException("Tipo de canal desconocido");
        }
        notificacion.setDestinatario(usuario);
        notificacion.setCodigo(request.getCodigo());
        notificacion.setMensaje(request.getMensaje());
        notificacion.setSituacion(request.getSituacion());
        return notificacion;
    }
}
