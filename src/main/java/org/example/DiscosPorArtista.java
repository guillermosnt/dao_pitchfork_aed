package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DiscosPorArtista {

    public static void getDiscosPorArtista(Connection conn) throws SQLException {
        String sql = """
                SELECT artist, COUNT(*) AS total, MAX(score) AS max_score, MIN(score) AS min_score
                FROM reviews
                GROUP BY artist
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            System.out.println("Artista: " + rs.getString("artist"));
            System.out.println("Total discos: " + rs.getInt("total"));
            System.out.println("Mayor nota: " + rs.getDouble("max_score"));
            System.out.println("Menor nota: " + rs.getDouble("min_score"));
            System.out.println("------------------------------------");
        }
    }
}
