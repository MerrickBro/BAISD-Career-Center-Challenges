
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Assignments {
    // --== Assignment Management ==--

    public static void assignmentMenu() {

        // Clean up any invalid assignments before showing menu
        DatabaseUtils.cleanInvalidAssignments();

        // Show the assignment management options to the user
        String[] options = {"Assign Technician to Vehicle", "View Assignments", "Unassign Technician from Vehicle", "Back to Main Menu"};
        int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Assignment Management", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        // Handle the user's choice
        switch (choice) {
            case 0 -> {
                assignTechnicianToVehicle();
            }
            case 1 -> {
                viewAssignments();
            }
            case 2 -> {
                unassignTechnicianFromVehicle();
            }
            case 3 -> {
                App.showMenu();
            }
            default -> {
                // Exit application if dialog is closed or invalid option selected
                JOptionPane.showMessageDialog(null, "Exiting application.");
                System.exit(0);
            }
        }
    }

    static void assignTechnicianToVehicle() {

        try {

            // Create statement for database queries
            Statement stmt = App.conn.createStatement();

            // --== Vehicle List ==--
            // Retrieve all vehicles
            String vehicleQuery = "SELECT vehicle_id, vehicle_name FROM vehicle;";
            var vehicleRs = stmt.executeQuery(vehicleQuery);

            // Build display list of vehicles
            StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
            while (vehicleRs.next()) {
                vehicleList.append(String.format(
                        "Vehicle ID: %s, Name: %s\n",
                        vehicleRs.getString("vehicle_id"),
                        vehicleRs.getString("vehicle_name")
                ));
            }

            // Input field for vehicle ID
            JTextField vehicleIdField = new JTextField();

            // Dialog message
            Object[] vehicleMessage = {
                vehicleList.toString(),
                "Enter the vehicle ID to assign a technician:",
                vehicleIdField
            };

            // Show dialog
            int option = JOptionPane.showConfirmDialog(null, vehicleMessage, "Assign Technician", JOptionPane.OK_CANCEL_OPTION);

            // Cancel pressed
            if (option != JOptionPane.OK_OPTION) {
                assignmentMenu();
                return;
            }

            // Get vehicle ID input
            String vehicleId = vehicleIdField.getText();

            // --== Validate Vehicle ==--
            // Check if vehicle exists
            String validateVehicleQuery = String.format(
                    "SELECT vehicle_name FROM vehicle WHERE vehicle_id='%s';",
                    vehicleId
            );

            var vehicleNameRs = stmt.executeQuery(validateVehicleQuery);

            if (!vehicleNameRs.next()) {
                JOptionPane.showMessageDialog(null, "No vehicle found with that ID.");
                assignmentMenu();
                return;
            }

            String vehicleName = vehicleNameRs.getString("vehicle_name");

            // --== Technician List ==--
            // Retrieve all technicians
            String technicianQuery = "SELECT employee_id, first_name, last_name FROM technician;";
            var techRs = stmt.executeQuery(technicianQuery);

            // Build display list of technicians
            StringBuilder technicianList = new StringBuilder("Technicians:\n");
            while (techRs.next()) {
                technicianList.append(String.format(
                        "Employee ID: %s, Name: %s %s\n",
                        techRs.getString("employee_id"),
                        techRs.getString("first_name"),
                        techRs.getString("last_name")
                ));
            }

            // Input field for employee ID
            JTextField employeeIdField = new JTextField();

            // Dialog message
            Object[] techMessage = {
                technicianList.toString(),
                "Enter the employee ID of the technician:",
                employeeIdField
            };

            // Show dialog
            option = JOptionPane.showConfirmDialog(null, techMessage, "Assign Technician", JOptionPane.OK_CANCEL_OPTION);

            // Cancel pressed
            if (option != JOptionPane.OK_OPTION) {
                assignmentMenu();
                return;
            }

            // Get employee ID input
            String employeeId = employeeIdField.getText();

            // --== Validate Technician ==--
            // Check if technician exists
            String validateTechQuery = String.format(
                    "SELECT first_name FROM technician WHERE employee_id='%s';",
                    employeeId
            );

            var techRs2 = stmt.executeQuery(validateTechQuery);

            if (!techRs2.next()) {
                JOptionPane.showMessageDialog(null, "No technician found with that employee ID.");
                assignmentMenu();
                return;
            }

            String firstName = techRs2.getString("first_name");

            // --== Insert Assignment ==--
            // Insert new assignment into linking table
            String insertQuery = String.format(
                    "INSERT INTO vehicle_technician_assignment (vehicle_id, employee_id) VALUES (%s, '%s');",
                    vehicleId, employeeId
            );

            stmt.executeUpdate(insertQuery);

            // Success message
            JOptionPane.showMessageDialog(null, firstName + " assigned to " + vehicleName + " successfully.");

        } catch (SQLException e) {
            // Handle SQL errors
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        assignmentMenu();
    }

    static void unassignTechnicianFromVehicle() {

        try {

            // Create statement for queries
            Statement stmt = App.conn.createStatement();

            // Query all current assignments with vehicle + technician info
            String query = """
            SELECT v.vehicle_id, v.vehicle_name, t.employee_id, t.first_name, t.last_name
            FROM vehicle v
            JOIN vehicle_technician_assignment vta ON v.vehicle_id = vta.vehicle_id
            JOIN technician t ON vta.employee_id = t.employee_id;
        """;

            var rs = stmt.executeQuery(query);

            // Build display list of assignments
            StringBuilder assignmentList = new StringBuilder("Assignments:\n");

            while (rs.next()) {
                assignmentList.append(String.format(
                        "Vehicle ID: %s, Vehicle Name: %s, Employee ID: %s, Technician Name: %s %s\n",
                        rs.getString("vehicle_id"),
                        rs.getString("vehicle_name"),
                        rs.getString("employee_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")
                ));
            }

            // Input fields for vehicle and employee IDs
            JTextField vehicleIdField = new JTextField();
            JTextField employeeIdField = new JTextField();

            // Dialog message
            Object[] message = {
                assignmentList.toString(),
                "Enter the vehicle ID to unassign:",
                vehicleIdField,
                "Enter the employee ID to unassign:",
                employeeIdField
            };

            // Show dialog
            int option = JOptionPane.showConfirmDialog(null, message, "Unassign Technician", JOptionPane.OK_CANCEL_OPTION);

            // Cancel pressed
            if (option != JOptionPane.OK_OPTION) {
                assignmentMenu();
                return;
            }

            // --== Retrieve Inputs ==--
            String vehicleId = vehicleIdField.getText();
            String employeeId = employeeIdField.getText();

            // --== Confirmation ==--
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Remove this technician from the vehicle?",
                    "Confirm Unassignment",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                assignmentMenu();
                return;
            }

            // Delete assignment
            String deleteQuery = String.format(
                    "DELETE FROM vehicle_technician_assignment WHERE vehicle_id='%s' AND employee_id='%s';",
                    vehicleId, employeeId
            );

            int rowsAffected = stmt.executeUpdate(deleteQuery);

            // Show result
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Technician unassigned from vehicle successfully.");
                unassignTechnicianFromVehicle(); // Allow repeated removals
            } else {
                JOptionPane.showMessageDialog(null, "No assignment found with that vehicle ID and employee ID.");
            }

        } catch (SQLException e) {
            // Handle SQL errors
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        assignmentMenu();
    }

    static void viewAssignments() {

        // --== Loop to allow repeated viewing ==--
        while (true) {

            try {

                // --== Query ==--
                // Get vehicle list with technician counts
                Statement stmt = App.conn.createStatement();
                String query = """
            SELECT v.vehicle_id, v.vehicle_name, COUNT(vta.employee_id) AS technician_count
            FROM vehicle v
            LEFT JOIN vehicle_technician_assignment vta ON v.vehicle_id = vta.vehicle_id
            GROUP BY v.vehicle_id, v.vehicle_name;
            """;

                var rs = stmt.executeQuery(query);

                // Build summary list
                StringBuilder assignmentList = new StringBuilder("Vehicle Assignments:\n");

                while (rs.next()) {
                    assignmentList.append(String.format(
                            "Vehicle ID: %s, Name: %s, Technicians Assigned: %d\n",
                            rs.getString("vehicle_id"),
                            rs.getString("vehicle_name"),
                            rs.getInt("technician_count")
                    ));
                }

                // Input field for vehicle ID
                JTextField vehicleIdField = new JTextField();

                Object[] message = {
                    assignmentList.toString(),
                    "Enter the vehicle ID to view assigned technicians:",
                    vehicleIdField
                };

                // Show dialog
                int option = JOptionPane.showConfirmDialog(null, message, "View Assignments", JOptionPane.OK_CANCEL_OPTION);

                // Cancel pressed
                if (option != JOptionPane.OK_OPTION) {
                    assignmentMenu();
                    return;
                }

                String vehicleId = vehicleIdField.getText();

                // --== Assigned Technicians Query ==--
                String assignedTechniciansQuery = String.format("""
            SELECT t.first_name, t.last_name
            FROM technician t
            JOIN vehicle_technician_assignment vta
            ON t.employee_id = vta.employee_id
            WHERE vta.vehicle_id='%s';
            """, vehicleId);

                var techRs = stmt.executeQuery(assignedTechniciansQuery);

                // Build technician list
                StringBuilder technicianList = new StringBuilder("Assigned Technicians:\n");

                while (techRs.next()) {
                    technicianList.append(String.format(
                            "%s %s\n",
                            techRs.getString("first_name"),
                            techRs.getString("last_name")
                    ));
                }

                // If no technicians assigned
                if (technicianList.toString().equals("Assigned Technicians:\n")) {
                    JOptionPane.showMessageDialog(null, "No technicians assigned to this vehicle.");
                } else {
                    JOptionPane.showMessageDialog(null, technicianList.toString());
                }

            } catch (SQLException e) {
                // Handle SQL errors
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
}
