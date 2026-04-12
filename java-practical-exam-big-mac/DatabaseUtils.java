
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

@SuppressWarnings("unused")
public class DatabaseUtils {

    /*
    // --== Table Creation Reference ==--
    // Contains SQL used to initially create all tables in the database.
    // Left here for reference/debugging, not executed at runtime.

    // Example: Drop table if needed
    // stmt.execute("DROP TABLE IF EXISTS dispatch_log;");

    // Technician table definition
    String technicianTable = """
        CREATE TABLE IF NOT EXISTS technician (
            technician_id INTEGER PRIMARY KEY AUTOINCREMENT,
            employee_id TEXT NOT NULL UNIQUE,
            first_name TEXT NOT NULL,
            last_name TEXT NOT NULL,
            status TEXT NOT NULL,
            pay_rate REAL NOT NULL CHECK(pay_rate >= 0),
            phone_number TEXT NOT NULL,
            emergency_name TEXT NOT NULL,
            emergency_phone TEXT NOT NULL
        );
    """;

    // Vehicle table definition
    String vehicleTable = """
        CREATE TABLE IF NOT EXISTS vehicle (
            vehicle_id INTEGER PRIMARY KEY AUTOINCREMENT,
            vehicle_name TEXT NOT NULL UNIQUE,
            fuel_capacity INTEGER NOT NULL CHECK(fuel_capacity > 0),
            current_fuel INTEGER NOT NULL CHECK(current_fuel >= 0 AND current_fuel <= fuel_capacity)
        );
    """;

    // Assignment table definition
    String assignmentTable = """
        CREATE TABLE IF NOT EXISTS vehicle_technician_assignment (
            vehicle_id INTEGER NOT NULL,
            employee_id TEXT NOT NULL,
            PRIMARY KEY (vehicle_id, employee_id),
            FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id) ON DELETE CASCADE,
            FOREIGN KEY (employee_id) REFERENCES technician(employee_id) ON DELETE CASCADE
        );
    """;

    // Admin table definition
    String adminTable = """
        CREATE TABLE IF NOT EXISTS admin_user (
            admin_id INTEGER PRIMARY KEY AUTOINCREMENT,
            username TEXT NOT NULL UNIQUE,
            password_hash TEXT NOT NULL
        );
    """;

    // Dispatch logs table definition
    String dispatchLogsTable = """
        CREATE TABLE IF NOT EXISTS dispatch_log (
            log_id INTEGER PRIMARY KEY AUTOINCREMENT,
            vehicle_id INTEGER NOT NULL,
            technicians TEXT NOT NULL,
            starting_fuel INTEGER NOT NULL,
            top_speed INTEGER NOT NULL,
            ending_distance INTEGER NOT NULL,
            ending_fuel INTEGER NOT NULL,
            final_status TEXT NOT NULL,
            incident_occurred BOOLEAN NOT NULL,
            recorded_incident TEXT,
            FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id) ON DELETE CASCADE
        );
    """;

    // Default admin user insert
    String adminUser = """
            INSERT INTO admin_user (username, password_hash)
            VALUES ('admin', 'password123'
        );
    """;

    // Execution examples (disabled)
    // stmt.execute(technicianTable);
    // stmt.execute(adminTable);
    // stmt.execute(vehicleTable);
    // stmt.execute(assignmentTable);
    // stmt.execute(dispatchLogsTable);
    // stmt.executeUpdate(adminUser);

    // Note: SQLite extension can be used to inspect database (northline.db)
     */
    // --== Cleaners / Migration ==--
    // Migrates old assignment table structure to new schema using employee_id instead of technician_id
    static void migrateAssignmentTable() throws SQLException {

        // Create SQL statement object
        Statement stmt = App.conn.createStatement();

        try {

            // Create new assignment table with updated schema
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS vehicle_technician_assignment_new (
                    vehicle_id INTEGER NOT NULL,
                    employee_id TEXT NOT NULL,
                    PRIMARY KEY (vehicle_id, employee_id),
                    FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id) ON DELETE CASCADE,
                    FOREIGN KEY (employee_id) REFERENCES technician(employee_id) ON DELETE CASCADE
                );
            """);

            // Copy data from old table into new table (mapping technician_id -> employee_id)
            stmt.executeUpdate("""
                INSERT INTO vehicle_technician_assignment_new (vehicle_id, employee_id)
                SELECT vta.vehicle_id, t.employee_id
                FROM vehicle_technician_assignment vta
                JOIN technician t ON vta.technician_id = t.technician_id;
            """);

            // Remove old table
            stmt.executeUpdate("DROP TABLE vehicle_technician_assignment;");

            // Rename new table to original name
            stmt.executeUpdate("""
                ALTER TABLE vehicle_technician_assignment_new
                RENAME TO vehicle_technician_assignment;
            """);

        } catch (SQLException e) {
            // Show error if migration fails
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Removes assignments that reference technicians that no longer exist
    static void cleanInvalidAssignments() {
        try {

            // Delete rows where employee_id is not found in technician table
            String query = """
                DELETE FROM vehicle_technician_assignment
                WHERE employee_id NOT IN (
                    SELECT employee_id FROM technician
                );
                """;

            // Execute cleanup query
            Statement stmt = App.conn.createStatement();
            stmt.executeUpdate(query);

        } catch (SQLException e) {
            // Show error if cleanup fails
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
