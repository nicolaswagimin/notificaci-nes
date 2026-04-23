package com.universidad.notificaciones.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notificaciones")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_canal", discriminatorType = DiscriminatorType.STRING)
public abstract class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private String mensaje;
    private LocalDateTime fechaEnvio;

    @Enumerated(EnumType.STRING)
    private EstadoNotificacion estado;

    @Enumerated(EnumType.STRING)
    private TipoSituacion situacion;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario destinatario;
}
