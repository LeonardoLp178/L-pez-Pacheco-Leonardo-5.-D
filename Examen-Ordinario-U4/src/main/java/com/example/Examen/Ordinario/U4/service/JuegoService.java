package com.example.Examen.Ordinario.U4.service;

import com.example.Examen.Ordinario.U4.entity.*;
import com.example.Examen.Ordinario.U4.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class JuegoService {
    @Autowired private JugadorRepository jugadorRepo;
    @Autowired private PartidaRepository partidaRepo;
    @Autowired private TiroRepository tiroRepo;

    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        Jugador j = jugadorRepo.findById(jugadorId).orElseThrow(() -> new RuntimeException("No existe"));
        if (!j.isActivo()) throw new RuntimeException("Jugador inactivo");
        if (j.getSaldo() < apuesta) throw new RuntimeException("Saldo insuficiente");

        j.setSaldo(j.getSaldo() - apuesta);
        jugadorRepo.save(j);

        Partida p = new Partida();
        p.setJugador(j);
        p.setApuesta(apuesta);
        p.setEstado("EN_JUEGO");
        p.setFecha(LocalDateTime.now());
        return partidaRepo.save(p);
    }

    public Tiro realizarTiro(Long partidaId) {
        Partida p = partidaRepo.findById(partidaId).orElseThrow();
        if (!"EN_JUEGO".equals(p.getEstado())) throw new RuntimeException("Partida no válida");

        Random r = new Random();
        int d1 = r.nextInt(6) + 1;
        int d2 = r.nextInt(6) + 1;
        int suma = d1 + d2;

        Tiro t = new Tiro();
        t.setPartida(p); t.setValorDado1(d1); t.setValorDado2(d2); t.setSuma(suma);

        if (suma == 7 || suma == 11) {
            t.setEsGanador(true);
            p.setEstado("FINALIZADA");
            p.getJugador().setSaldo(p.getJugador().getSaldo() + (p.getApuesta() * 2));
            jugadorRepo.save(p.getJugador());
        } else if (suma == 2 || suma == 3 || suma == 12) {
            t.setEsGanador(false);
            p.setEstado("FINALIZADA");
        }
        partidaRepo.save(p);
        return tiroRepo.save(t);
    }

    public void finalizarManual(Long id) {
        Partida p = partidaRepo.findById(id).orElseThrow();
        p.setEstado("FINALIZADA");
        partidaRepo.save(p);
    }

    public void recargar(Long id, double m) {
        Jugador j = jugadorRepo.findById(id).orElseThrow();
        j.setSaldo(j.getSaldo() + m);
        jugadorRepo.save(j);
    }

    public List<Partida> historial(Long id) {
        return partidaRepo.findByJugadorId(id);
    }
}