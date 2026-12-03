package com.example.audionorte.database;

import java.sql.*;

public class ConexionMySQL {

    private static final String URL =
            "jdbc:mysql://localhost:3306/audionorte" +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Santiago";
    private static final String USUARIO = "usuario_audio";
    private static final String CLAVE = System.getenv ("AUDIO_PASSWORD");

    public static Connection abrir () throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
    public static void cerrar(Connection cn) throws SQLException {
        if (cn != null) {
            cn.close();
        }
    }
}

