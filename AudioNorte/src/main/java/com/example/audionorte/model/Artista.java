// indica que la clase pertenece a la capa model, donde estaran los onjetos
// y la logica de negocio de nuestra aplicacion.
package com.example.audionorte.model;

// Clase y atributos.
public class Artista {

    private String codigo;
    private String nombre;
    private String correo;

    //Constructor parametrizado

    public Artista(String codigo, String nombre, String correo) {
        setCodigo(codigo);
        setNombre(nombre);
        setCorreo(correo);
    }

    // getter permiten obtener el valor del atributo

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("El código es obligatorio");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        int arroba = correo.indexOf("@");
        int punto = correo.lastIndexOf(".");

        if (arroba <= 0 || punto <= arroba + 1 ||
                punto == correo.length() - 1 ||
                arroba != correo.lastIndexOf("@") ||
                correo.contains(" ")) {
            throw new IllegalArgumentException("Correo no válido");
        }

        this.correo = correo;
    }
}
