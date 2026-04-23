package com.universidad.notificaciones.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("SMS")
public class NotificacionSMS extends Notificacion {
    private String numeroTelefono;
    private String operadorMovil;
}
