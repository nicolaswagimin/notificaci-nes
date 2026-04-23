package com.universidad.notificaciones.service.strategy;

import com.universidad.notificaciones.model.*;
import org.springframework.stereotype.Component;

@Component
public class PushEnvioStrategy implements NotificacionStrategy {
    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionPush push = (NotificacionPush) notificacion;
        System.out.println("Enviando PUSH a: " + push.getTokenDispositivo());
        push.setEstado(EstadoNotificacion.ENVIADO);
    }
    @Override
    public boolean soportaCanal(TipoCanal canal) {
        return TipoCanal.APP_MOVIL.equals(canal);
    }
}
