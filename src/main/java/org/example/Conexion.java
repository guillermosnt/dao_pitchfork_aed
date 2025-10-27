package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Conexion instancia;
    private static Connection connection;

    private static final String URL = "jdbc:sqlite:src/pitchfork.db";

    private Conexion() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(URL);
            System.out.println("Conexión establecida correctamente...");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public static Connection getConnection() throws SQLException {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return connection;
    }


    public static void crearTablas() throws SQLException {
        Connection conn = getConnection();
        String sql = "CREATE TABLE IF NOT EXISTS artists (" +
                "id INTEGER PRIMARY KEY, " +
                "nombre TEXT NOT NULL)";
        conn.createStatement().execute(sql);
    }
}
