package com.example.Examen.Ordinario.U4.controller;
import com.example.Examen.Ordinario.U4.dto.RecargaDTO;
import com.example.Examen.Ordinario.U4.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {
    @Autowired private JuegoService service;

    @PutMapping("/{id}/recargar")
    public void recargar(@PathVariable Long id, @RequestBody RecargaDTO dto) {
        service.recargar(id, dto.getMonto());
    }

    @GetMapping("/{id}/historial")
    public Object historial(@PathVariable Long id) {
        return service.historial(id);
    }
}