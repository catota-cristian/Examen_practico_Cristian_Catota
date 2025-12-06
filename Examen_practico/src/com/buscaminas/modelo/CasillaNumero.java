package com.buscaminas.modelo;

public class CasillaNumero extends CasillaVacia {
    @Override
    public char getCaracterRepresentacion() {
        if (marcada) return '♠';
        if (!descubierta) return '▼';
        return (char)('0' + minasAlrededor);
    }
}