package com.buscaminas.modelo;

public class CasillaVacia extends Casilla {
    public CasillaVacia() {
        super(false);
    }
    
    @Override
    public void descubrir() {
        this.descubierta = true;
    }
    
    @Override
    public char getCaracterRepresentacion() {
        if (marcada) return 'F';
        if (!descubierta) return '▼';
        if (minasAlrededor > 0) return (char)('0' + minasAlrededor);
        return ' ';
    }
}