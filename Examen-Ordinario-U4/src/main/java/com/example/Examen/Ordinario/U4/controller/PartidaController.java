package com.example.Examen.Ordinario.U4.controller;
import com.example.Examen.Ordinario.U4.dto.PartidaRequestDTO;
import com.example.Examen.Ordinario.U4.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {
    @Autowired private JuegoService service;

    @PostMapping("/iniciar")
    public Object iniciar(@RequestBody PartidaRequestDTO dto) {
        return service.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PostMapping("/{id}/tiro")
    public Object tirar(@PathVariable Long id) {
        return service.realizarTiro(id);
    }

    @PatchMapping("/{id}/finalizar")
    public void finalizar(@PathVariable Long id) {
        service.finalizarManual(id);
    }
}