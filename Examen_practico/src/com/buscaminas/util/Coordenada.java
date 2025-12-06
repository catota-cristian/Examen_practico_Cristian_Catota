package com.buscaminas.util;

public class Coordenada {
    private int fila;
    private int columna;
    
    public Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }
    
    public static Coordenada parsear(String input) throws IllegalArgumentException {
        try {
            String[] partes = input.split(" ");
            if (partes.length != 2) throw new IllegalArgumentException();
            
            int fila = Integer.parseInt(partes[0]) - 1;
            int columna = Integer.parseInt(partes[1]) - 1;
            
            if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10) {
                throw new IllegalArgumentException();
            }
            
            return new Coordenada(fila, columna);
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato: 'fila columna' (1-10)");
        }
    }
    
    public int getFila() { return fila; }
    public int getColumna() { return columna; }
}