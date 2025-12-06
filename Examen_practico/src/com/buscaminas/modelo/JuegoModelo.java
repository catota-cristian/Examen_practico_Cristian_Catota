package com.buscaminas.modelo;

import java.io.Serializable;

public class JuegoModelo implements Serializable {
    private static final long serialVersionUID = 1L;
    private Tablero tablero;
    private boolean juegoActivo;
    private boolean juegoGanado;
    
    public JuegoModelo() {
        this.tablero = new Tablero();
        this.juegoActivo = true;
        this.juegoGanado = false;
    }
    
    public void realizarJugada(int fila, int columna) {
        if (!juegoActivo) return;
        
        Casilla casilla = tablero.getCasilla(fila, columna);
        if (casilla == null) return;
        
        if (casilla.isTieneMina()) {
            juegoActivo = false;
            juegoGanado = false;
            tablero.revelarTodasMinas();
        } else {
            tablero.descubrirCasilla(fila, columna);
            
            if (tablero.haGanado()) {
                juegoActivo = false;
                juegoGanado = true;
            }
        }
    }
    
    public void marcarCasilla(int fila, int columna) {
        Casilla casilla = tablero.getCasilla(fila, columna);
        if (casilla != null && !casilla.isDescubierta()) {
            casilla.setMarcada(!casilla.isMarcada());
        }
    }
    
    // Getters públicos
    public Tablero getTablero() { return tablero; }
    public boolean isJuegoActivo() { return juegoActivo; }
    public boolean isJuegoGanado() { return juegoGanado; }
}