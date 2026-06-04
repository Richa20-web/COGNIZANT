import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BasicJDBCConnection {
    // SQLite connection string
    private static final String DB_URL = "jdbc:sqlite:students.db";

    public static void main(String[] args) {
        System.out.println("=== Basic JDBC Connection using SQLite ===");
        
        // 1. Load JDBC driver (optional but recommended in older specifications, SQLite jar handles this)
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("SQLite JDBC Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: SQLite JDBC Driver not found. Please ensure the JAR is on the classpath.");
            return;
        }

        // 2. Establish connection and execute queries
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            
            System.out.println("Connection established to database: students.db");

            // 3. Create a table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    "name TEXT NOT NULL, " +
                                    "grade TEXT NOT NULL" +
                                    ");";
            stmt.execute(createTableSQL);
            System.out.println("Table 'students' ensured to exist.");

            // 4. Insert dummy data if table is empty
            ResultSet checkRs = stmt.executeQuery("SELECT COUNT(*) FROM students;");
            checkRs.next();
            if (checkRs.getInt(1) == 0) {
                System.out.println("Table empty. Inserting sample records...");
                stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Alice Smith', 'A');");
                stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Bob Jones', 'B');");
                stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Charlie Brown', 'C');");
            }
            checkRs.close();

            // 5. Execute SELECT query
            System.out.println("\n--- Querying Students List ---");
            String selectSQL = "SELECT id, name, grade FROM students;";
            try (ResultSet rs = stmt.executeQuery(selectSQL)) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String grade = rs.getString("grade");
                    System.out.println("ID: " + id + " | Name: " + name + " | Grade: " + grade);
                }
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed: " + e.getMessage());
        }
    }
}
