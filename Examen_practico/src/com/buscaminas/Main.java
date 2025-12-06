package com.buscaminas;

import com.buscaminas.controlador.Controlador;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BUSCAMINAS - POO ===");
        System.out.println("Examen Práctico Final\n");
        
        try {
            Controlador controlador = new Controlador();
            controlador.iniciar();
        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n=== Programa finalizado ===");
    }
}