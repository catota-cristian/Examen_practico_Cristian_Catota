package com.buscaminas.vista;

import com.buscaminas.modelo.JuegoModelo;
import com.buscaminas.modelo.Tablero;
import com.buscaminas.modelo.Casilla;
import java.util.Scanner;

public class VistaConsola implements Vista {
    private Scanner scanner;
    
    public VistaConsola() {
        scanner = new Scanner(System.in);
    }
    
    @Override
    public void mostrarTablero(JuegoModelo modelo) {
        if (modelo == null) {
            System.out.println("No hay juego activo.");
            return;
        }
        
        Tablero tablero = modelo.getTablero();
        System.out.println("\n    1 2 3 4 5 6 7 8 9 10");
        System.out.println("   +-------------------+");
        
        for (int i = 0; i < tablero.getFilas(); i++) {
            System.out.printf("%2d |", i + 1);
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Casilla casilla = tablero.getCasilla(i, j);
                System.out.print(casilla.getCaracterRepresentacion() + " ");
            }
            System.out.println("|");
        }
        
        System.out.println("   +-------------------+");
        System.out.println("Casillas: " + tablero.getCasillasDescubiertas() + 
                         "/" + (100 - tablero.getMinasTotales()) + 
                         " | Minas: " + tablero.getMinasTotales());
        
        if (!modelo.isJuegoActivo()) {
            System.out.println("\n--- " + 
                (modelo.isJuegoGanado() ? "¡GANASTE!" : "¡PERDISTE!") + " ---");
        }
    }
    
    @Override
    public String obtenerEntradaMenu() {
        System.out.print("Opción (1-3): ");
        return scanner.nextLine().trim();
    }
    
    @Override
    public String obtenerEntradaJugada() {
        System.out.println("\n1. Descubrir | 2. Marcar | 3. Guardar | 4. Cargar | 5. Salir");
        System.out.print("Opción (1-5): ");
        String opcion = scanner.nextLine().trim();
        
        if (opcion.equals("1") || opcion.equals("2")) {
            System.out.print("Fila (1-10): ");
            String fila = scanner.nextLine().trim();
            System.out.print("Columna (1-10): ");
            String columna = scanner.nextLine().trim();
            
            try {
                int f = Integer.parseInt(fila) - 1;
                int c = Integer.parseInt(columna) - 1;
                
                if (f >= 0 && f < 10 && c >= 0 && c < 10) {
                    return (opcion.equals("1") ? "D " : "M ") + f + " " + c;
                }
            } catch (NumberFormatException e) {}
            return "INVALID";
        } 
        else if (opcion.equals("3")) return "S";
        else if (opcion.equals("4")) return "C";
        else if (opcion.equals("5")) return "EXIT";
        else return "INVALID";
    }
    
    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println("> " + mensaje);
        System.out.print("Enter para continuar...");
        scanner.nextLine();
    }
    
    @Override
    public void limpiarPantalla() {
        for (int i = 0; i < 20; i++) System.out.println();
    }
    
    @Override
    public void mostrarMenuInicial() {
        System.out.println("=== BUSCAMINAS ===");
        System.out.println("1. Nuevo Juego");
        System.out.println("2. Cargar Juego");
        System.out.println("3. Salir");
    }
}