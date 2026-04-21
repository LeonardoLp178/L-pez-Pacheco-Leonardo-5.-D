package com.example.Examen.Ordinario.U4.entity;
import jakarta.persistence.*;

@Entity
public class Tiro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int valorDado1;
    private int valorDado2;
    private int suma;
    private boolean esGanador;
    @ManyToOne
    private Partida partida;

    public int getValorDado1() { 
        return valorDado1; 
    }
    public void setValorDado1(int v) {
         this.valorDado1 = v; 
        }
    public int getValorDado2() {
         return valorDado2; 
        }
    public void setValorDado2(int v) {
         this.valorDado2 = v; 
        }
    public int getSuma() {
         return suma; 
        }
    public void setSuma(int s) {
         this.suma = s; 
        }
    public boolean isEsGanador() {
         return esGanador; 
        }
    public void setEsGanador(boolean g) {
         this.esGanador = g; 
        }
    public void setPartida(Partida p) {
         this.partida = p; 
        }
    public Partida getPartida() {
         return partida; 
        }
}