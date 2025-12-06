package com.buscaminas.excepciones;

public class MinaExplotadaException extends BuscaminasException {
    public MinaExplotadaException(String coordenada) {
        super("¡Mina en " + coordenada + "!");
    }
}