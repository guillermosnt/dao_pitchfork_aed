package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ArtistasDAO {

    public int insertar(Connection conn, Artistas cualquierCosa) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO artists values (?,?)");
        pstmt.setInt(1, cualquierCosa.id);
        pstmt.setString(2, cualquierCosa.nombre);
        return pstmt.executeUpdate();
    }

    public Artistas getById(Connection conn, int id) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM artists WHERE id = ?");
        pstmt.setInt(1, id);
        var rs = pstmt.executeQuery();
        if (rs.next()) {
            return new Artistas(rs.getInt("id"), rs.getString("nombre"));
        }
        return null;
    }

    public int eliminar(Connection conn, int id) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM artists WHERE id = ?");
        pstmt.setInt(1, id);
        return pstmt.executeUpdate();
    }

    public int actualizar(Connection conn, Artistas artista) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("UPDATE artists SET nombre = ? WHERE id = ?");
        pstmt.setString(1, artista.getNombre());
        pstmt.setInt(2, artista.getId());
        return pstmt.executeUpdate();
    }
}
