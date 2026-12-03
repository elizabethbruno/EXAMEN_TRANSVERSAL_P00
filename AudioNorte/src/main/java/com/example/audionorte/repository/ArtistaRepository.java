package com.example.audionorte.repository;

import com.example.audionorte.dao.ArtistaDAO;
import com.example.audionorte.model.Artista;
import java.util.List;

public class ArtistaRepository {
    private final ArtistaDAO dao;
    public ArtistaRepository(ArtistaDAO dao) {
        this.dao = dao;
    }
    public List<Artista> listar() {
        return dao.listar();
    }
    public void guardar (Artista artista) {
        if (dao.buscar(artista.getCodigo()) != null) {
            throw new IllegalArgumentException("El artista ya existe");
        }
        dao.guardar(artista);
    }
    public Artista buscar (String codigo) {
        return dao.buscar(codigo);
    }
}
