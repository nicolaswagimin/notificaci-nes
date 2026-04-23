package com.universidad.notificaciones.service.strategy;

import com.universidad.notificaciones.model.*;
import org.springframework.stereotype.Component;

@Component
public class EmailEnvioStrategy implements NotificacionStrategy {
    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionEmail email = (NotificacionEmail) notificacion;
        System.out.println("Enviando EMAIL a: " + email.getEmailDestino());
        email.setEstado(EstadoNotificacion.ENVIADO);
    }
    @Override
    public boolean soportaCanal(TipoCanal canal) {
        return TipoCanal.EMAIL.equals(canal);
    }
}
