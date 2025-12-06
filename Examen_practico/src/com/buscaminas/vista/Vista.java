package com.buscaminas.vista;

import com.buscaminas.modelo.JuegoModelo;

public interface Vista {
    void mostrarTablero(JuegoModelo modelo);
    void mostrarMensaje(String mensaje);
    void limpiarPantalla();
    void mostrarMenuInicial();
    String obtenerEntradaMenu();
    String obtenerEntradaJugada();
}