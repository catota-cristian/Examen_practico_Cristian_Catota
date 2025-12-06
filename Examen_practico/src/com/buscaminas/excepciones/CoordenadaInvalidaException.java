package com.buscaminas.excepciones;

public class CoordenadaInvalidaException extends BuscaminasException {
    public CoordenadaInvalidaException(String coordenada) {
        super("Coordenada inválida: " + coordenada);
    }
}