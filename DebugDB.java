package util;
import java.sql.*;

public class DebugDB {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM vehicles");
            if (rs.next()) {
                System.out.println("✅ Connection OK, total  vehicles: " + rs.getInt("total"));
            } else {
                System.out.println("⚠️ Result not found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
