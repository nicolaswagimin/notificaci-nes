package com.universidad.notificaciones.service.strategy;

import com.universidad.notificaciones.model.Notificacion;
import com.universidad.notificaciones.model.TipoCanal;

public interface NotificacionStrategy {
    void enviar(Notificacion notificacion);
    boolean soportaCanal(TipoCanal canal);
}
