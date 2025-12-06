package com.buscaminas.modelo;

public abstract class Casilla {
    protected boolean tieneMina;
    protected boolean descubierta;
    protected boolean marcada;
    protected int minasAlrededor;
    
    public Casilla(boolean tieneMina) {
        this.tieneMina = tieneMina;
        this.descubierta = false;
        this.marcada = false;
        this.minasAlrededor = 0;
    }
    
    public abstract void descubrir();
    public abstract char getCaracterRepresentacion();
    
    // Getters y setters
    public boolean isTieneMina() { return tieneMina; }
    public boolean isDescubierta() { return descubierta; }
    public boolean isMarcada() { return marcada; }
    public int getMinasAlrededor() { return minasAlrededor; }
    
    public void setDescubierta(boolean descubierta) { this.descubierta = descubierta; }
    public void setMarcada(boolean marcada) { this.marcada = marcada; }
    public void setMinasAlrededor(int minasAlrededor) { 
        this.minasAlrededor = minasAlrededor; 
    }
}