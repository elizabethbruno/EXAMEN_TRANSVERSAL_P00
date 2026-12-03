package com.example.audionorte.model;

public class Mezcla extends OrdenAudio {

    private String genero;
    private String entrega;

    public Mezcla(String codigo, String descripcion, int cantidadSesiones, String estado, Artista artista, String genero, String entrega) {
        super(codigo, descripcion, cantidadSesiones, estado, artista);
        setGenero (genero);
        setEntrega (entrega);
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (!"VOZ".equals(genero)&& !"INSTRUMENTAL".equals(genero)) {
            throw new IllegalArgumentException("Genero no valido");
        }
        this.genero = genero;
    }

    public String getEntrega() {
        return entrega;
    }

    public void setEntrega(String entrega) {
        if (!"DIGITAL".equals(entrega)&& !"MASTERIZADA".equals(entrega)) {
            throw new IllegalArgumentException("Entrega no valida");
        }
        this.entrega = entrega;
    }


    @Override
    public int calcularValor() {
        int tarifa;
        int recargo;

        if (genero.equals("VOZ")) {
            tarifa = 2000;
        } else {
            tarifa = 3500;
        }

        if (entrega.equals("DIGITAL")) {
            recargo = 0;
        } else {
            recargo = 500;
        }
        return getCantidadSesiones() * (tarifa + recargo);
    }

    @Override
    public String obtenerResumen() {
        return "Mezcla - Codigo: " + getCodigo()
                + "-Descripcion: " + getDescripcion()
                + "-Genero: " + genero
                + "-Entrega: " + entrega;
    }
}
