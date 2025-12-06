package com.buscaminas.excepciones;

public class CasillaYaDescubiertaException extends BuscaminasException {
    public CasillaYaDescubiertaException(String coordenada) {
        super("Casilla " + coordenada + " ya descubierta.");
    }
}