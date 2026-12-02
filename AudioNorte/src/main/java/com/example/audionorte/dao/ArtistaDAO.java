package com.example.audionorte.dao;

import com.example.audionorte.model.Artista;
import java.util.List;

public interface ArtistaDAO {

    List<Artista> listar();
    void guardar (Artista artista);
    Artista buscar (String codigo);
}
