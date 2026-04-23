package com.universidad.notificaciones.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("EMAIL")
public class NotificacionEmail extends Notificacion {
    private String asunto;
    private String emailDestino;
    private String archivosAdjuntosUrl;
}
