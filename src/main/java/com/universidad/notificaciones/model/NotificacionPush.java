package com.universidad.notificaciones.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("APP_MOVIL")
public class NotificacionPush extends Notificacion {
    private String tokenDispositivo;
    private String sistemaOperativo;
    private String urlImagenMiniatura;
}
