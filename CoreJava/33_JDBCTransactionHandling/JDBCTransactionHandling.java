import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCTransactionHandling {
    private static final String DB_URL = "jdbc:sqlite:bank.db";

    public static void main(String[] args) {
        System.out.println("=== JDBC Transaction Management ===");

        // Setup bank database
        setupDatabase();

        System.out.println("\nInitial Balances:");
        displayBalances();

        // 1. Perform a successful transfer
        System.out.println("\nAttempting Transfer: $200 from Account 1 (Alice) to Account 2 (Bob)...");
        transferFunds(1, 2, 200.0);
        displayBalances();

        // 2. Perform a failed transfer (insufficient funds) -> should rollback
        System.out.println("\nAttempting Transfer: $1000 from Account 1 (Alice) to Account 2 (Bob)...");
        transferFunds(1, 2, 1000.0);
        displayBalances();

        // 3. Perform a failed transfer (recipient doesn't exist) -> should rollback
        System.out.println("\nAttempting Transfer: $100 from Account 1 (Alice) to Account 99 (Invalid)...");
        transferFunds(1, 99, 100.0);
        displayBalances();
    }

    private static void setupDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            
            // Re-create accounts table
            stmt.execute("DROP TABLE IF EXISTS accounts;");
            stmt.execute("CREATE TABLE accounts (" +
                         "id INTEGER PRIMARY KEY, " +
                         "owner TEXT NOT NULL, " +
                         "balance REAL NOT NULL CHECK(balance >= 0)" + // Constraint: balance cannot be negative
                         ");");

            // Insert initial accounts
            stmt.executeUpdate("INSERT INTO accounts (id, owner, balance) VALUES (1, 'Alice', 500.0);");
            stmt.executeUpdate("INSERT INTO accounts (id, owner, balance) VALUES (2, 'Bob', 300.0);");
            System.out.println("Database and accounts initialized.");
            
        } catch (SQLException e) {
            System.out.println("Database setup failed: " + e.getMessage());
        }
    }

    private static void transferFunds(int fromId, int toId, double amount) {
        Connection conn = null;
        PreparedStatement debitStmt = null;
        PreparedStatement creditStmt = null;

        try {
            conn = DriverManager.getConnection(DB_URL);
            
            // Disable auto-commit to begin a transaction block
            conn.setAutoCommit(false);

            // Step A: Debit the sender
            String debitSql = "UPDATE accounts SET balance = balance - ? WHERE id = ?;";
            debitStmt = conn.prepareStatement(debitSql);
            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, fromId);
            int rowsDebited = debitStmt.executeUpdate();

            if (rowsDebited == 0) {
                throw new SQLException("Debit failed: Account " + fromId + " not found.");
            }

            // Step B: Credit the recipient
            String creditSql = "UPDATE accounts SET balance = balance + ? WHERE id = ?;";
            creditStmt = conn.prepareStatement(creditSql);
            creditStmt.setDouble(1, amount);
            creditStmt.setInt(2, toId);
            int rowsCredited = creditStmt.executeUpdate();

            if (rowsCredited == 0) {
                throw new SQLException("Credit failed: Recipient Account " + toId + " not found.");
            }

            // If we reach here, both statements ran without SQLite exceptions
            conn.commit();
            System.out.println("Transaction COMMITTED successfully.");

        } catch (SQLException e) {
            System.out.println("Transaction FAILED (" + e.getMessage() + ") - Initiating ROLLBACK...");
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Rollback completed. Database state restored.");
                } catch (SQLException ex) {
                    System.out.println("Error rolling back transaction: " + ex.getMessage());
                }
            }
        } finally {
            // Close statement resources and reset auto-commit
            try {
                if (debitStmt != null) debitStmt.close();
                if (creditStmt != null) creditStmt.close();
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    private static void displayBalances() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, owner, balance FROM accounts;")) {
            
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Owner: " + rs.getString("owner") + 
                                   " | Balance: $" + rs.getDouble("balance"));
            }
        } catch (SQLException e) {
            System.out.println("Error querying balances: " + e.getMessage());
        }
    }
}
