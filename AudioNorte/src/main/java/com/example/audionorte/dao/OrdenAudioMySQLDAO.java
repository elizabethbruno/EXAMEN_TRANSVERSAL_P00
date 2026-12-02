package com.example.audionorte.dao;

import com.example.audionorte.database.ConexionMySQL;
import com.example.audionorte.model.Artista;
import com.example.audionorte.model.Grabacion;
import com.example.audionorte.model.Mezcla;
import com.example.audionorte.model.OrdenAudio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class OrdenAudioMySQLDAO implements OrdenAudioDAO {
    private static final String SELECT =
            "SELECT o.codigo, o.tipo, o.descripcion, o.sesiones, o.estado," +
                    "a.codigo AS codigo_artista, a.nombre, a.correo, " +
                    "g.pistas, g.formato, m.genero, m.entrega " +
                    "FROM orden_audio o " +
                    "JOIN artista a ON o.codigo_artista = a.codigo " +
                    "LEFT JOIN grabacion g ON o.codigo = g.codigo_orden " +
                    "LEFT JOIN mezcla m ON o.codigo = m.codigo_orden";

    @Override
    public List<OrdenAudio> listar() {
        List<OrdenAudio> datos = new ArrayList<>();
        String sql = SELECT + " ORDER BY o.codigo";

        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                datos.add(mapear(rs));
            }
            return datos;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro al listar ordenes", e);
        }
    }

    @Override
    public void guardar(OrdenAudio orden) {
        String sql = "INSERT INTO orden_audio " +
                "(tipo, descripcion, sesiones, estado, codigo_artista, codigo) " +
                "VALUES (?, ?, ?, ?, ?, ?) ";

        try (Connection cn = ConexionMySQL.abrir()) {
            cn.setAutoCommit(false);

            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                asignar(ps, orden);
                if (ps.executeUpdate() == 0) {
                    throw new SQLException("No se pudo guardar la orden");
                }
                guardarDetalle(cn, orden);
                cn.commit();
            } catch (SQLException | RuntimeException e) {
                cn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al guardar orden", e);
        }
    }

    @Override
    public void actualizar(OrdenAudio orden) {

        String sql = "UPDATE orden_audio SET tipo=?, descripcion=?, " +
                "sesiones=?, estado=?, codigo_artista=? WHERE codigo=?";

        try (Connection cn = ConexionMySQL.abrir()) {

            cn.setAutoCommit(false);

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                asignar(ps, orden);

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Codigo inexistente");
                }

                eliminarDetalle(cn, orden.getCodigo());
                guardarDetalle(cn, orden);

                cn.commit();

            } catch (SQLException | RuntimeException e) {
                cn.rollback();
                throw e;

            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al actualizar orden", e);
        }

    }

    @Override
    public void eliminar(String codigo) {
        String sql = "DELETE FROM orden_audio WHERE codigo=?";

        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            if (ps.executeUpdate() == 0) {
                throw new IllegalStateException("Codigo inexistente");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al eliminar orden", e);
        }
    }

    @Override
    public OrdenAudio buscar(String codigo) {
        String sql = SELECT + " WHERE o.codigo = ?";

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
            throw new IllegalStateException("Error al buscar orden", e);
        }
    }

    private OrdenAudio mapear(ResultSet rs) throws SQLException {

        Artista artista = new Artista(
                rs.getString("codigo_artista"),
                rs.getString("nombre"),
                rs.getString("Correo")
        );

        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int sesiones = rs.getInt("sesiones");
        String estado = rs.getString("estado");
        String tipo = rs.getString("tipo");

        if ("GRABACION".equals(tipo)) {
            return new Grabacion(codigo, descripcion, sesiones, estado, artista,
                    rs.getInt("pistas"),
                    rs.getString("formato")
            );
        } else if ("MEZCLA".equals(tipo)) {
            return new Mezcla(
                    codigo, descripcion, sesiones, estado, artista,
                    rs.getString("genero"),
                    rs.getString("entrega")
            );
        }
        throw new IllegalStateException("Tipo de orden no valida");
    }

    private String obtenerTipo(OrdenAudio orden) {
        if (orden instanceof Grabacion) {
            return "GRABACION";
        } else if (orden instanceof Mezcla) {
            return "MEZCLA";
        }
        throw new IllegalStateException("Tipo no valido");
    }

    private void asignar(PreparedStatement ps, OrdenAudio orden) throws SQLException {
        ps.setString(1, obtenerTipo(orden));
        ps.setString(2, orden.getDescripcion());
        ps.setInt(3, orden.getCantidadSesiones());
        ps.setString(4, orden.getEstado());
        ps.setString(5, orden.getArtista().getCodigo());
        ps.setString(6, orden.getCodigo());
    }

    private void guardarDetalle(Connection cn, OrdenAudio orden) throws SQLException {
        if (orden instanceof Grabacion) {
            Grabacion g = (Grabacion) orden;
            String sql = "INSERT INTO grabacion " +
                    "(codigo_orden, pistas,formato) VALUES (?, ?, ?)";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, g.getCodigo());
                ps.setInt(2, g.getPistas());
                ps.setString(3, g.getFormato());

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Error al guardar grabacion");
                }
            }
        } else if (orden instanceof Mezcla) {
            Mezcla m = (Mezcla) orden;

            String sql = "INSERT INTO mezcla " +
                    "(codigo_orden, genero, entrega) VALUES (?, ?, ?)";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, m.getCodigo());
                ps.setString(2, m.getGenero());
                ps.setString(3, m.getEntrega());

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Error al guardar mezcla");
                }
            }
        }
    }

    private void eliminarDetalle(Connection cn, String codigo) throws SQLException {

        String sqlGrabacion = "DELETE FROM grabacion WHERE codigo_orden=?";
        String sqlMezcla = "DELETE FROM mezcla WHERE codigo_orden=?";

        try (PreparedStatement ps1 = cn.prepareStatement(sqlGrabacion);
             PreparedStatement ps2 = cn.prepareStatement(sqlMezcla)) {

            ps1.setString(1, codigo);
            ps2.setString(1, codigo);

            int filas = ps1.executeUpdate() + ps2.executeUpdate();

            if (filas != 1) {
                throw new SQLException("Detalle de orden inconsistente");
            }
        }
    }
}

