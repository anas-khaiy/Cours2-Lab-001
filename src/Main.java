import java.sql.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/test_java", "root", "");


            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DROP TABLE IF EXISTS DevData");
            stmt.executeUpdate(
                    "CREATE TABLE DevData (" +
                            "Developpeurs VARCHAR(32), " +
                            "Jour CHAR(11), " +
                            "NbScripts INTEGER)"
            );


            stmt.executeUpdate("INSERT INTO DevData VALUES ('ALAMI', 'Lundi', 1)");
            stmt.executeUpdate("INSERT INTO DevData VALUES ('WAFI', 'Lundi', 2)");
            stmt.executeUpdate("INSERT INTO DevData VALUES ('SLAMI', 'Mardi', 9)");


            ResultSet rs1 = stmt.executeQuery(
                    "SELECT Developpeurs, Jour, MAX(NbScripts) FROM DevData GROUP BY Jour");
            System.out.println("Max scripts par jour :");
            while (rs1.next()) {
                System.out.println(rs1.getString(1) + " | " + rs1.getString(2) + " | " + rs1.getInt(3));
            }


            ResultSet rs2 = stmt.executeQuery(
                    "SELECT Developpeurs, SUM(NbScripts) AS Total " +
                            "FROM DevData GROUP BY Developpeurs ORDER BY Total DESC");
            System.out.println("\nClassement des développeurs :");
            while (rs2.next()) {
                System.out.println(rs2.getString(1) + " | " + rs2.getInt(2));
            }


            ResultSet rs3 = stmt.executeQuery("SELECT SUM(NbScripts) FROM DevData");
            if (rs3.next()) {
                System.out.println("\nTotal scripts semaine : " + rs3.getInt(1));
            }


            PreparedStatement ps = conn.prepareStatement(
                    "SELECT SUM(NbScripts) FROM DevData WHERE Developpeurs = ?");
            ps.setString(1, "ALAMI");
            ResultSet rs4 = ps.executeQuery();
            if (rs4.next()) {
                System.out.println("\nTotal scripts pour ALAMI : " + rs4.getInt(1));
            }


        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }



    }
}