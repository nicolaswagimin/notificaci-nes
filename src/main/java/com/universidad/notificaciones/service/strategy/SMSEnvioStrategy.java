package com.universidad.notificaciones.service.strategy;

import com.universidad.notificaciones.model.*;
import org.springframework.stereotype.Component;

@Component
public class SMSEnvioStrategy implements NotificacionStrategy {
    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionSMS sms = (NotificacionSMS) notificacion;
        System.out.println("Enviando SMS a: " + sms.getNumeroTelefono());
        sms.setEstado(EstadoNotificacion.ENVIADO);
    }
    @Override
    public boolean soportaCanal(TipoCanal canal) {
        return TipoCanal.SMS.equals(canal);
    }
}
