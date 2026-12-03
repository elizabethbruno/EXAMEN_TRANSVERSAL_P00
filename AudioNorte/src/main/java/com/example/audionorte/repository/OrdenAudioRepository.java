package com.example.audionorte.repository;

import com.example.audionorte.dao.OrdenAudioDAO;
import com.example.audionorte.model.OrdenAudio;
import java.util.ArrayList;
import java.util.List;

public class OrdenAudioRepository {

    private final OrdenAudioDAO dao;

    public OrdenAudioRepository(OrdenAudioDAO dao) {
        this.dao = dao;
    }

    public List<OrdenAudio> listar() {
        return dao.listar();
    }

    public List<OrdenAudio> listar(String texto) {
        List<OrdenAudio> datos = new ArrayList<>();
        texto = texto.trim().toLowerCase();
        for (OrdenAudio orden: dao.listar()) {
            if (orden.getCodigo().toLowerCase().contains(texto) ||
            orden.getArtista().getNombre().toLowerCase().contains(texto)) {
                datos.add(orden);
            }
        }

        return datos;
    }

    public OrdenAudio buscar(String codigo) {
        return dao.buscar(codigo);
    }

    public void guardar(OrdenAudio orden) {

        if(dao.buscar(orden.getCodigo()) != null) {
            throw new IllegalArgumentException("El código ya existe");
        }

        if (!"PENDIENTE".equals(orden.getEstado())) {
            throw new IllegalArgumentException("La orden debe iniciar en PENDIENTE");
        }

        dao.guardar(orden);
    }

    public void actualizar(OrdenAudio orden) {

        OrdenAudio actual = dao.buscar(orden.getCodigo());

        if (actual == null) {
            throw new IllegalArgumentException("La orden no existe");
        }

        if ("FINALIZADA".equals(actual.getEstado())) {
            throw new IllegalArgumentException("No se puede editar una orden finalizada");

        }

        validarEstado(actual.getEstado(), orden.getEstado());

        dao.actualizar(orden);

    }

    public void eliminar(String codigo) {

        OrdenAudio actual = dao.buscar(codigo);

        if (actual == null) {
            throw new IllegalArgumentException("La orden no existe");
        }

        if ("FINALIZADA".equals(actual.getEstado())) {
            throw new IllegalArgumentException("No se puede eliminar una orden finalizada");
        }

        dao.eliminar(codigo);
    }

    private void validarEstado(String actual, String nuevo) {
        if (actual.equals(nuevo)) {
            return;
        }

        if ("PENDIENTE".equals(actual) && "EN_PROCESO".equals(nuevo)) {
            return;
        }

        if ("EN_PROCESO".equals(actual) && "FINALIZADA".equals(nuevo)) {
            return;
        }

        throw new IllegalArgumentException("Cambio de estado no permitido");
    }

}
