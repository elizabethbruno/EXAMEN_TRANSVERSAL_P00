package com.example.audionorte.dao;

import com.example.audionorte.model.OrdenAudio;
import java.util.List;

public interface OrdenAudioDAO {
    List<OrdenAudio> listar();
    void guardar (OrdenAudio orden);
    void actualizar (OrdenAudio orden);
    void eliminar (String codigo);
    OrdenAudio buscar (String codigo);

}
