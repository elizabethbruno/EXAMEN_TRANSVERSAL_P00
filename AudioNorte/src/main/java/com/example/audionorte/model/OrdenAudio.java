package com.example.audionorte.model;

public abstract class OrdenAudio implements Resumible {

    private String codigo;
    private String descripcion;
    private int cantidadSesiones;
    private String estado;
    private Artista artista;

    public OrdenAudio(String codigo, String descripcion, int cantidadSesiones,
                      String estado, Artista artista) {

        if (codigo == null || !codigo.startsWith("AUD-") || codigo.length() != 8) {
            throw new IllegalArgumentException("El código debe tener formaro AUD-0000");
        }

        for (int i = 4; i < 8; i++) {
            if(codigo.charAt(i) < '0' || codigo.charAt(i) > '9') {
                throw new IllegalArgumentException("Codigo no válido");

            }
        }

        this.codigo = codigo;
        setDescripcion(descripcion);
        setCantidadSesiones(cantidadSesiones);
        setEstado(estado);
        setArtista(artista);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }
        this.descripcion = descripcion;
    }

    public int getCantidadSesiones() {
        return cantidadSesiones;
    }

    public void setCantidadSesiones(int cantidadSesiones) {
        if(cantidadSesiones < 1 || cantidadSesiones > 100) {
            throw new IllegalArgumentException("Las sesiones deben estar entre 1 y 100");
        }
        this.cantidadSesiones = cantidadSesiones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!"PENDIENTE".equals(estado) &&
        !"EN_PROCESO".equals(estado) &&
        !"FINALIZADA".equals(estado)) {
            throw new IllegalArgumentException("Estado no válido");
        }
        this.estado = estado;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        if (artista == null) {
            throw new IllegalArgumentException("El artista es obligatoria");
        }
        this.artista = artista;

    }

    public abstract int calcularValor();
}
