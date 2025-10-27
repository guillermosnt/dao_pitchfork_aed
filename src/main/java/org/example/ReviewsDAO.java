package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReviewsDAO {

    public ArrayList<Reviews> getRockOMetal(Connection conn) throws SQLException {
        ArrayList<Reviews> lista = new ArrayList<>();

        String sql = """
                SELECT r.title, r.artist, r.score, r.pub_date
                FROM reviews r
                JOIN genres g ON r.reviewid = g.reviewid
                WHERE g.genre IN ('Rock', 'Metal')
                ORDER BY r.score DESC
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            Reviews review = new Reviews(
                    rs.getInt("reviewid"),
                    rs.getString("title"),
                    rs.getString("artist"),
                    rs.getString("url"),
                    rs.getDouble("score"),
                    rs.getInt("best_new_music") == 1,
                    rs.getString("author"),
                    rs.getString("author_type"),
                    rs.getString("pub_date"),
                    rs.getInt("pub_weekday"),
                    rs.getInt("pub_day"),
                    rs.getInt("pub_month"),
                    rs.getInt("pub_year")
            );
            lista.add(review);
        }

        return lista;
    }
}
