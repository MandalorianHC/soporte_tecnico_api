package com.empresa.soporte.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.empresa.soporte.model.Solicitud;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    private List<Solicitud> solicitudes = new ArrayList<>();

    @Override
    public List<Solicitud> listar() {
        return solicitudes;
    }

    @Override
    public Solicitud guardar(Solicitud solicitud) {
        solicitudes.add(solicitud);
        return solicitud;
    }

    @Override
    public Solicitud actualizar(Long id, Solicitud solicitud) {
        for (Solicitud s : solicitudes) {
            if (s.getId().equals(id)) {
                s.setDescripcion(solicitud.getDescripcion());
                s.setEstado(solicitud.getEstado());
            }
        }
        return solicitud;
    }

    @Override
    public void eliminar(Long id) {
        solicitudes.removeIf(s -> s.getId().equals(id));
    }
}