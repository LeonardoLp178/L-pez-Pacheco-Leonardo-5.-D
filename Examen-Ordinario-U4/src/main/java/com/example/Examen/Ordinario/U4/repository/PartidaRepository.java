package com.example.Examen.Ordinario.U4.repository;
import com.example.Examen.Ordinario.U4.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByJugadorId(Long jugadorId);
}