import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Data Access Object (DAO) for Student Table
class StudentDAO {
    private static final String DB_URL = "jdbc:sqlite:students_dao.db";

    public StudentDAO() {
        // Ensure table exists on initialization
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "name TEXT NOT NULL, " +
                         "grade TEXT NOT NULL" +
                         ");";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }

    // Insert student using PreparedStatement
    public void insertStudent(String name, String grade) {
        String sql = "INSERT INTO students(name, grade) VALUES(?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, grade);
            pstmt.executeUpdate();
            System.out.println("Inserted: " + name + " with grade " + grade);
            
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // Update student grade using PreparedStatement
    public void updateStudentGrade(int id, String newGrade) {
        String sql = "UPDATE students SET grade = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newGrade);
            pstmt.setInt(2, id);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Updated ID " + id + " to new grade " + newGrade);
            } else {
                System.out.println("No student found with ID " + id);
            }
            
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // Print all students
    public void displayAllStudents() {
        String sql = "SELECT id, name, grade FROM students";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- Student Database Records ---");
            boolean recordsExist = false;
            while (rs.next()) {
                recordsExist = true;
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Name: " + rs.getString("name") + 
                                   " | Grade: " + rs.getString("grade"));
            }
            if (!recordsExist) {
                System.out.println("No records found.");
            }
            System.out.println("--------------------------------");
            
        } catch (SQLException e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }
}

public class JDBCInsertUpdate {
    public static void main(String[] args) {
        System.out.println("=== JDBC Insert and Update Operations (DAO Pattern) ===");
        
        StudentDAO dao = new StudentDAO();
        
        // 1. Initial State
        dao.displayAllStudents();
        
        // 2. Insert records
        System.out.println("Inserting new records...");
        dao.insertStudent("David Miller", "B");
        dao.insertStudent("Emily Watson", "A");
        dao.displayAllStudents();
        
        // 3. Update records
        System.out.println("Updating David Miller's grade to A...");
        dao.updateStudentGrade(1, "A"); // ID 1 represents David Miller (first insert in new DB)
        dao.displayAllStudents();
    }
}
