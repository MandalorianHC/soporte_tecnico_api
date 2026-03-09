package com.empresa.soporte.service;

import java.util.List;
import com.empresa.soporte.model.Solicitud;

public interface SolicitudService {

    List<Solicitud> listar();

    Solicitud guardar(Solicitud solicitud);

    Solicitud actualizar(Long id, Solicitud solicitud);

    void eliminar(Long id);
}