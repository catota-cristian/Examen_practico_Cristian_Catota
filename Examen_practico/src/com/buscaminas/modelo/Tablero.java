package com.buscaminas.modelo;

import java.io.Serializable;
import java.util.Random;

public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;
    private Casilla[][] casillas;
    private int filas = 10;
    private int columnas = 10;
    private int minasTotales = 10;
    private int casillasDescubiertas = 0;
    
    public Tablero() {
        casillas = new Casilla[filas][columnas];
        inicializarTablero();
        colocarMinas();
        calcularMinasAlrededor();
    }
    
    private void inicializarTablero() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                casillas[i][j] = new CasillaVacia();
            }
        }
    }
    
    private void colocarMinas() {
        Random rand = new Random();
        int minasColocadas = 0;
        
        while (minasColocadas < minasTotales) {
            int fila = rand.nextInt(filas);
            int columna = rand.nextInt(columnas);
            
            if (!casillas[fila][columna].isTieneMina()) {
                Casilla casillaConMina = new Casilla(true) {
                    @Override
                    public void descubrir() {
                        this.descubierta = true;
                    }
                    
                    @Override
                    public char getCaracterRepresentacion() {
                        if (marcada) return 'F';
                        if (!descubierta) return '▼';
                        return '*';
                    }
                };
                casillas[fila][columna] = casillaConMina;
                minasColocadas++;
            }
        }
    }
    
    private void calcularMinasAlrededor() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!casillas[i][j].isTieneMina()) {
                    int minas = contarMinasAlrededor(i, j);
                    casillas[i][j].setMinasAlrededor(minas);
                    if (minas > 0) {
                        // Crear nueva casilla número
                        CasillaNumero casillaNumero = new CasillaNumero();
                        casillaNumero.setMinasAlrededor(minas);
                        casillas[i][j] = casillaNumero;
                    }
                }
            }
        }
    }
    
    private int contarMinasAlrededor(int fila, int columna) {
        int count = 0;
        for (int i = Math.max(0, fila - 1); i <= Math.min(filas - 1, fila + 1); i++) {
            for (int j = Math.max(0, columna - 1); j <= Math.min(columnas - 1, columna + 1); j++) {
                if (!(i == fila && j == columna) && casillas[i][j].isTieneMina()) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public void descubrirCasilla(int fila, int columna) {
        if (casillas[fila][columna].isDescubierta()) return;
        
        casillas[fila][columna].descubrir();
        casillasDescubiertas++;
        
        if (casillas[fila][columna].getMinasAlrededor() == 0 && 
            !casillas[fila][columna].isTieneMina()) {
            descubrirAdyacentes(fila, columna);
        }
    }
    
    private void descubrirAdyacentes(int fila, int columna) {
        for (int i = Math.max(0, fila - 1); i <= Math.min(filas - 1, fila + 1); i++) {
            for (int j = Math.max(0, columna - 1); j <= Math.min(columnas - 1, columna + 1); j++) {
                if (!casillas[i][j].isDescubierta() && !casillas[i][j].isTieneMina()) {
                    descubrirCasilla(i, j);
                }
            }
        }
    }
    
    public void revelarTodasMinas() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (casillas[i][j].isTieneMina()) {
                    casillas[i][j].setDescubierta(true);
                }
            }
        }
    }
    
    public boolean haGanado() {
        return casillasDescubiertas == (filas * columnas - minasTotales);
    }
    
    // Getters públicos
    public Casilla getCasilla(int fila, int columna) {
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            return casillas[fila][columna];
        }
        return null;
    }
    
    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public int getMinasTotales() { return minasTotales; }
    public int getCasillasDescubiertas() { return casillasDescubiertas; }
}