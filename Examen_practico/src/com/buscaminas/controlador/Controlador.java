package com.buscaminas.controlador;

import com.buscaminas.modelo.JuegoModelo;
import com.buscaminas.vista.Vista;
import com.buscaminas.vista.VistaConsola;
import com.buscaminas.persistencia.GestorGuardado;
import com.buscaminas.excepciones.*;
import com.buscaminas.modelo.Casilla;

public class Controlador {
    private JuegoModelo modelo;
    private Vista vista;
    
    public Controlador() {
        this.vista = new VistaConsola();
    }
    
    public void iniciar() {
        boolean ejecutando = true;
        
        while (ejecutando) {
            vista.limpiarPantalla();
            vista.mostrarMenuInicial();
            String opcion = vista.obtenerEntradaMenu();
            
            switch (opcion) {
                case "1":
                    modelo = new JuegoModelo();
                    ejecutarJuego();
                    break;
                case "2":
                    modelo = GestorGuardado.cargarJuego();
                    if (modelo != null) ejecutarJuego();
                    else vista.mostrarMensaje("No hay juego guardado.");
                    break;
                case "3":
                    ejecutando = false;
                    break;
                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        }
        
        vista.mostrarMensaje("¡Gracias por jugar!");
    }
    
    private void ejecutarJuego() {
        while (modelo != null && modelo.isJuegoActivo()) {
            vista.limpiarPantalla();
            vista.mostrarTablero(modelo);
            
            String input = vista.obtenerEntradaJugada();
            
            if (input.equals("EXIT")) {
                modelo = null;
                return;
            }
            
            try {
                procesarComando(input);
            } catch (BuscaminasException e) {
                vista.mostrarMensaje(e.getMessage());
            } catch (Exception e) {
                vista.mostrarMensaje("Error: " + e.getMessage());
            }
        }
        
        if (modelo != null) {
            vista.limpiarPantalla();
            vista.mostrarTablero(modelo);
            vista.mostrarMensaje("Juego terminado.");
        }
    }
    
    private void procesarComando(String input) throws BuscaminasException {
        if (input.equals("INVALID")) {
            throw new BuscaminasException("Entrada inválida.");
        }
        
        String[] partes = input.split(" ");
        
        try {
            switch (partes[0]) {
                case "D":
                    int fila = Integer.parseInt(partes[1]);
                    int columna = Integer.parseInt(partes[2]);
                    descubrirCasilla(fila, columna);
                    break;
                case "M":
                    fila = Integer.parseInt(partes[1]);
                    columna = Integer.parseInt(partes[2]);
                    marcarCasilla(fila, columna);
                    break;
                case "S":
                    GestorGuardado.guardarJuego(modelo);
                    vista.mostrarMensaje("Juego guardado.");
                    break;
                case "C":
                    JuegoModelo cargado = GestorGuardado.cargarJuego();
                    if (cargado != null) modelo = cargado;
                    break;
            }
        } catch (Exception e) {
            throw new BuscaminasException("Error en comando.");
        }
    }
    
    private void descubrirCasilla(int fila, int columna) throws BuscaminasException {
        if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10) {
            throw new CoordenadaInvalidaException(fila + "," + columna);
        }
        
        Casilla casilla = modelo.getTablero().getCasilla(fila, columna);
        
        if (casilla.isDescubierta()) {
            throw new CasillaYaDescubiertaException(fila + "," + columna);
        }
        
        if (casilla.isMarcada()) {
            throw new BuscaminasException("Casilla marcada.");
        }
        
        modelo.realizarJugada(fila, columna);
        
        if (casilla.isTieneMina()) {
            throw new MinaExplotadaException(fila + "," + columna);
        }
    }
    
    private void marcarCasilla(int fila, int columna) throws BuscaminasException {
        if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10) {
            throw new CoordenadaInvalidaException(fila + "," + columna);
        }
        
        Casilla casilla = modelo.getTablero().getCasilla(fila, columna);
        
        if (casilla.isDescubierta()) {
            throw new BuscaminasException("Casilla ya descubierta.");
        }
        
        modelo.marcarCasilla(fila, columna);
    }
}