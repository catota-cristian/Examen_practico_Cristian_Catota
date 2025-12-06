package com.buscaminas.persistencia;

import com.buscaminas.modelo.JuegoModelo;
import java.io.*;

public class GestorGuardado {
    private static final String ARCHIVO = "buscaminas_save.dat";
    
    public static void guardarJuego(JuegoModelo modelo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO))) {
            oos.writeObject(modelo);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
    
    public static JuegoModelo cargarJuego() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) return null;
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO))) {
            return (JuegoModelo) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar: " + e.getMessage());
            return null;
        }
    }
}