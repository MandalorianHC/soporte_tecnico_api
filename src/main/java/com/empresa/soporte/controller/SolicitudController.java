package com.empresa.soporte.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

import com.empresa.soporte.model.Solicitud;
import com.empresa.soporte.service.SolicitudService;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    @Autowired
    private SolicitudService solicitudService;

    @GetMapping
    public List<Solicitud> listar(){
        return solicitudService.listar();
    }

    @PostMapping
    public Solicitud crear(@RequestBody Solicitud solicitud){
        return solicitudService.guardar(solicitud);
    }

    @PutMapping("/{id}")
    public Solicitud actualizar(@PathVariable Long id, @RequestBody Solicitud solicitud){
        return solicitudService.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        solicitudService.eliminar(id);
    }
}