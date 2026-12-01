package com.example.audionorte.model;

public class Grabacion extends OrdenAudio {
    private int pistas;
    private String formato;

    public Grabacion(String codigo, String descripcion, int cantidadSesiones, String estado, Artista artista, int pistas, String formato) {

        super(codigo, descripcion, cantidadSesiones, estado, artista);
        setPistas (pistas);
        setFormato (formato);
    }

    public int getPistas() {
        return pistas;
    }

    public void setPistas(int pistas) {
        if  (pistas < 0 || pistas > 500) {
            throw  new IllegalArgumentException("Las pistas deben estar entre 1 y 500");
        }
        this.pistas = pistas;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        if (!"MONO".equals(formato)&&!"ESTEREO".equals(formato)) {
            throw  new IllegalArgumentException("Formato no valido");
        }
        this.formato = formato;
    }


    @Override
    public int calcularValor() {
        int tarifa;
        if (formato.equals("MONO")) {
            tarifa = 50;
        } else{
            tarifa = 150;
        }
        return getCantidadSesiones() * pistas * tarifa;
    }

    @Override
    public String obtenerResumen() {
        return "Grabacion - Codigo: " + getCodigo()
                +" -Descripcion: " + getDescripcion()
                +" -Pistas: " + pistas
                +" -Formato: " + formato;
    }
}
