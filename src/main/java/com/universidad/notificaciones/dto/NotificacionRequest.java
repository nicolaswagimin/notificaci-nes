package com.universidad.notificaciones.dto;

import com.universidad.notificaciones.model.TipoCanal;
import com.universidad.notificaciones.model.TipoSituacion;
import lombok.Data;

@Data
public class NotificacionRequest {
    private String identificacionUsuario;
    private TipoSituacion situacion;
    private TipoCanal canal;
    private String mensaje;
    private String codigo;
    private String asuntoEmail; 
}
