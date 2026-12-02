package com.example.audionorte.dao;

import com.example.audionorte.database.ConexionMySQL;
import com.example.audionorte.model.Artista;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistaMySQLDAO implements ArtistaDAO {


    @Override
    public List<Artista> listar() {
        List<Artista> datos = new ArrayList<>();
        String sql = "SELECT * FROM artista ORDER BY codigo";

        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                datos.add(mapear(rs));
            }
            return datos;
        } catch (SQLException e) {
            throw new IllegalArgumentException("Error al listar artistas", e);
        }
    }

    @Override
    public void guardar(Artista artista) {
        String sql = "INSERT INTO artista (codigo, nombre, correo) VALUES(?,?,?)";

        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, artista.getCodigo());
            ps.setString(2, artista.getNombre());
            ps.setString(3, artista.getCorreo());

            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException("No se pudo guardar el artista");
            }

        } catch (SQLException e) {
            throw new IllegalArgumentException("Error al guardar artista", e);
        }
    }

    @Override
    public Artista buscar(String codigo) {
        String sql = "SELECT * FROM artista WHERE codigo = ?";

        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new IllegalArgumentException("Error al buscar artista", e);
        }
    }

    private Artista mapear (ResultSet rs) throws SQLException {
        return new Artista (
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("correo")
        );
    }
}