import java.sql.*;

public class DatabaseHandler {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");
    /*
     * README
     * Before running this project:
     * 1. Set an environment variable named DB_PASSWORD with your PostgreSQL password.
     * 2. Ensure PostgreSQL is running and accessible on localhost:5432.
     *
     * Note: I have externalized the password to avoid exposing my personal credentials.
     * Replace DB_PASSWORD with your own value before execution.
     */

    // Inserts a converted temperature into the database
    public static void insertTemperature(double value) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Statement stmt = conn.createStatement();

            // Create table if it does not already exist
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS TemperatureRecords (id SERIAL PRIMARY KEY, value DOUBLE PRECISION)");

            // Prepare and execute insert statement for the temperature value
            PreparedStatement ps = conn.prepareStatement("INSERT INTO TemperatureRecords(value) VALUES (?)");
            ps.setDouble(1, value);
            ps.executeUpdate();

            ps.close();
            stmt.close();
        } catch (SQLException e) {
            // Handle database errors gracefully
            System.err.println("Database error: " + e.getMessage());
        }
    }

    // Displays all stored temperatures from the database
    public static void displayTemperatures() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Statement stmt = conn.createStatement();

            // Query all records from the TemperatureRecords table
            ResultSet rs = stmt.executeQuery("SELECT * FROM TemperatureRecords");

            System.out.println("Temperatures in DB:");
            while (rs.next()) {
                // Print each stored temperature value
                System.out.println(rs.getDouble("value"));
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            // Handle database errors gracefully
            System.err.println("Database error: " + e.getMessage());
        }
    }
}

