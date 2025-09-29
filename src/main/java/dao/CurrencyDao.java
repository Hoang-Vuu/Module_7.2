package dao;

import datasource.MariaDBConnection;
import java.sql.*;

public class CurrencyDao {
    public double getRateByAbbreviation(String abbreviation) throws SQLException {
        String sql = "SELECT rate_to_usd FROM Currency WHERE abbreviation = ?";
        try (Connection conn = MariaDBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, abbreviation);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("rate_to_usd");
            } else {
                throw new SQLException("Currency not found: " + abbreviation);
            }
        }
    }
}
