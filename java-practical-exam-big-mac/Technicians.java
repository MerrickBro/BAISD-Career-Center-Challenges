
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Technicians {
    // --== Technician Management ==--

    public static void technicianMenu() {

        // Show the technician management options to the user
        String[] options = {"Add Technician", "Delete Technician", "View Technicians", "Update Technician", "Back to Main Menu"};
        int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Technician Management",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        // Handle the user's choice
        switch (choice) {
            case 0 -> {
                addTechnician();
            }
            case 1 -> {
                deleteTechnician();
            }
            case 2 -> {
                viewTechnicians();
            }
            case 3 -> {
                updateTechnician();
            }
            case 4 -> {
                App.showMenu();
            }
            default -> {
                // Exit application if dialog is closed or invalid option selected
                JOptionPane.showMessageDialog(null, "Exiting application.");
                System.exit(0);
            }
        }
    }

    static void addTechnician() {

        // --== Fields ==--
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField payRateField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emergencyContactNameField = new JTextField();
        JTextField emergencyContactPhoneField = new JTextField();

        // --== Message ==--
        Object[] message = {
            "First Name:", firstNameField,
            "Last Name:", lastNameField,
            "Pay Rate:", payRateField,
            "Phone Number:", phoneField,
            "Emergency Contact Name:", emergencyContactNameField,
            "Emergency Contact Phone:", emergencyContactPhoneField
        };

        // --== Show Dialog ==--
        int option = JOptionPane.showConfirmDialog(null, message, "Add Technician", JOptionPane.OK_CANCEL_OPTION);

        // If the user selects "Cancel" or closes the dialog, return to the technician menu
        if (option != JOptionPane.OK_OPTION) {
            technicianMenu();
            return;
        }

        // --== Get User Input ==--
        String first_name = firstNameField.getText();
        String last_name = lastNameField.getText();
        double payRate;
        try {
            payRate = Double.parseDouble(payRateField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Pay Rate must be a valid number.");
            addTechnician();
            return;
        }
        String phone = ValidationUtils.normalizePhone(phoneField.getText());
        String emergencyContactName = emergencyContactNameField.getText();
        String emergencyContactPhone = ValidationUtils.normalizePhone(emergencyContactPhoneField.getText());

        // --== Generate Employee ID ==--
        String prefix = first_name.length() >= 3
                ? first_name.substring(0, 3)
                : first_name;
        String employeeId = prefix.toUpperCase() + (int) (Math.random() * 1000);

        // Validate the input data
        if (!ValidationUtils.validateTechnicianData(first_name, last_name, payRate, phone, emergencyContactName, emergencyContactPhone)) {
            addTechnician();
            return;
        }

        // --== Insert Technician into Database ==--
        try {
            Statement stmt = App.conn.createStatement();
            String query = String.format(
                    "INSERT INTO technician (employee_id, first_name, last_name, status, pay_rate, phone_number, emergency_name, emergency_phone) VALUES ('%s', '%s', '%s', 'Available', %f, '%s', '%s', '%s');",
                    employeeId, first_name, last_name, payRate, phone, emergencyContactName, emergencyContactPhone
            );
            stmt.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Technician added successfully!\nEmployee ID: " + employeeId);
        } catch (SQLException e) { // Catch any SQL exceptions and show the error message to the user
            JOptionPane.showMessageDialog(null, "Error adding technician: " + e.getMessage());
        }

        technicianMenu();
    }

    static void deleteTechnician() {

        try {

            // --== Technician List ==--
            Statement stmt = App.conn.createStatement();
            String query = "SELECT employee_id, first_name, last_name FROM technician;";
            var rs = stmt.executeQuery(query);

            // Build a list of technicians to show to the user
            StringBuilder technicianList = new StringBuilder("Technicians:\n");
            while (rs.next()) {
                technicianList.append(String.format(
                        "Employee ID: %s, Name: %s %s\n",
                        rs.getString("employee_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")
                ));
            }

            // --== Input Field ==--
            JTextField employeeIdField = new JTextField();

            // --== Message ==--
            Object[] message = {
                technicianList.toString(),
                "Enter the employee ID of the technician to delete:",
                employeeIdField
            };

            // --== Show Dialog ==--
            int option = JOptionPane.showConfirmDialog(
                    null,
                    message,
                    "Delete Technician",
                    JOptionPane.OK_CANCEL_OPTION
            );

            // Cancel pressed
            if (option != JOptionPane.OK_OPTION) {
                technicianMenu();
                return;
            }

            // --== Get Employee ID ==--
            String employeeId = employeeIdField.getText();

            // --== High Impact Confirmation ==--
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "This will permanently delete the technician.\nContinue?",
                    "Confirm Technician Deletion",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                technicianMenu();
                return;
            }

            // --== Delete Technician ==--
            String deleteQuery = String.format(
                    "DELETE FROM technician WHERE employee_id = '%s';",
                    employeeId
            );

            // --== Update Assignments Table ==--
            DatabaseUtils.cleanInvalidAssignments();

            // --== Execute Delete Query ==--
            int rowsAffected = stmt.executeUpdate(deleteQuery);

            /* If rowsAffected is greater than 0, the delete was successful;
            otherwise, no technician was found with that employee ID */
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Technician deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No technician found with the given employee ID.");
            }

        } // Catch any SQL exceptions and show the error message to the user
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        technicianMenu();
    }

    static void updateTechnician() {

        String employeeId;

        try {

            // --== Technician List ==--
            Statement stmt = App.conn.createStatement();
            String query = "SELECT employee_id, first_name, last_name FROM technician;";
            var rs = stmt.executeQuery(query);

            // Build a list of technicians to show to the user
            StringBuilder technicianList = new StringBuilder("Technicians:\n");
            while (rs.next()) {
                technicianList.append(String.format(
                        "Employee ID: %s, Name: %s %s\n",
                        rs.getString("employee_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")
                ));
            }

            // --== Ask Which Technician ==--
            JTextField employeeIdField = new JTextField();

            // --== Message ==--
            Object[] message = {
                technicianList.toString(),
                "Enter the employee ID of the technician to update:",
                employeeIdField
            };

            // --== Show Dialog ==--
            int option = JOptionPane.showConfirmDialog(
                    null,
                    message,
                    "Update Technician",
                    JOptionPane.OK_CANCEL_OPTION
            );

            // Cancel pressed
            if (option != JOptionPane.OK_OPTION) {
                technicianMenu();
                return;
            }

            // --== Get Employee ID ==--
            employeeId = employeeIdField.getText();

        } catch (SQLException e) { // Catch any SQL exceptions and show the error message to the user
            JOptionPane.showMessageDialog(null, e.getMessage());
            technicianMenu();
            return;
        }

        // --== Fields ==--
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField payRateField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emergencyContactNameField = new JTextField();
        JTextField emergencyContactPhoneField = new JTextField();

        // --== Load Technician Data ==--
        try {

            // --== Load Current Data ==--
            Statement stmt = App.conn.createStatement();
            String query = String.format(
                    "SELECT * FROM technician WHERE employee_id = '%s';",
                    employeeId
            );

            // --== Execute Query ==--
            var rs = stmt.executeQuery(query);

            // If a technician is found with the given employee ID, populate the fields with their current data, otherwise show an error message and return to the technician menu
            if (rs.next()) {

                // Populate fields with current data
                firstNameField.setText(rs.getString("first_name"));
                lastNameField.setText(rs.getString("last_name"));
                payRateField.setText(String.valueOf(rs.getDouble("pay_rate")));
                phoneField.setText(ValidationUtils.formatPhone(rs.getString("phone_number")));
                emergencyContactNameField.setText(rs.getString("emergency_name"));
                emergencyContactPhoneField.setText(ValidationUtils.formatPhone(rs.getString("emergency_phone")));

            } else {
                JOptionPane.showMessageDialog(null, "No technician found with the given employee ID.");
                technicianMenu();
                return;
            }

        } catch (SQLException e) { // Catch any SQL exceptions and show the error message to the user
            JOptionPane.showMessageDialog(null, e.getMessage());
            technicianMenu();
            return;
        }

        // --== Update Form ==--
        Object[] message = {
            "First Name:", firstNameField,
            "Last Name:", lastNameField,
            "Pay Rate:", payRateField,
            "Phone Number:", phoneField,
            "Emergency Contact Name:", emergencyContactNameField,
            "Emergency Contact Phone:", emergencyContactPhoneField
        };

        // --== Show Dialog ==--
        int option = JOptionPane.showConfirmDialog(
                null,
                message,
                "Update Technician",
                JOptionPane.OK_CANCEL_OPTION
        );

        // Cancel pressed
        if (option != JOptionPane.OK_OPTION) {
            technicianMenu();
            return;
        }

        // --== Update Database ==--
        String first_name = firstNameField.getText();
        String last_name = lastNameField.getText();
        double payRate;
        try {
            payRate = Double.parseDouble(payRateField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Pay Rate must be a valid number.");
            updateTechnician();
            return;
        }
        String phone = ValidationUtils.normalizePhone(phoneField.getText());
        String emergencyContactName = emergencyContactNameField.getText();
        String emergencyContactPhone = ValidationUtils.normalizePhone(emergencyContactPhoneField.getText());

        // Validate the input data
        if (!ValidationUtils.validateTechnicianData(first_name, last_name, payRate, phone, emergencyContactName, emergencyContactPhone)) {
            updateTechnician();
            return;
        }

        // --== Update Technician in Database ==--
        try {

            // --== Update Technician ==--
            Statement stmt = App.conn.createStatement();

            // --== Update Query ==--
            String query = String.format(
                    "UPDATE technician SET first_name='%s', last_name='%s', pay_rate=%f, phone_number='%s', emergency_name='%s', emergency_phone='%s' WHERE employee_id='%s';",
                    first_name, last_name, payRate, phone, emergencyContactName, emergencyContactPhone, employeeId
            );

            // --== Execute Update Query ==--
            int rowsAffected = stmt.executeUpdate(query);

            /* If rowsAffected is greater than 0, the update was successful;
            otherwise no technician was found with that employee ID (which shouldn't happen since we already checked, but just in case) */
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Technician updated successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No technician found with the given employee ID.");
            }

        } catch (SQLException e) { // Catch any SQL exceptions and show the error message to the user
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        technicianMenu();
    }

    static void viewTechnicians() {

        // --== Loop to allow viewing multiple technicians without returning to the menu each time ==--
        while (true) {

            try {

                // --== Technician List ==--
                Statement stmt = App.conn.createStatement();
                String query = "SELECT employee_id, first_name, last_name FROM technician;";
                var rs = stmt.executeQuery(query);

                // Build a list of technicians to show to the user
                StringBuilder technicianList = new StringBuilder("Technicians:\n");
                while (rs.next()) {
                    technicianList.append(String.format(
                            "Employee ID: %s, Name: %s %s\n",
                            rs.getString("employee_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name")
                    ));
                }

                // --== Input Field ==--
                JTextField employeeIdField = new JTextField();

                // --== Message ==--
                Object[] message = {
                    technicianList.toString(),
                    "Enter the employee ID to view full information:",
                    employeeIdField
                };

                // --== Show Dialog ==--
                int option = JOptionPane.showConfirmDialog(
                        null,
                        message,
                        "View Technicians",
                        JOptionPane.OK_CANCEL_OPTION
                );

                // --== Cancel returns to menu ==--
                if (option != JOptionPane.OK_OPTION) {
                    technicianMenu();
                    return;
                }

                // --== Get Employee ID ==--
                String employeeId = employeeIdField.getText();

                // --== Fetch Technician Info ==--
                String infoQuery = String.format(
                        "SELECT * FROM technician WHERE employee_id = '%s';",
                        employeeId
                );

                // --== Execute Query ==--
                var infoRs = stmt.executeQuery(infoQuery);

                /* If a technician is found with the given employee ID, show their full information; 
                otherwise show an error message and return to the technician menu */
                if (infoRs.next()) {

                    // Build the information message to show to the user
                    String infoMessage = String.format(
                            """
                            Employee ID: %s
                            Name: %s %s
                            Status: %s
                            Pay Rate: %.2f
                            Phone Number: %s
                            Emergency Contact Name: %s
                            Emergency Contact Phone: %s
                            """,
                            infoRs.getString("employee_id"),
                            infoRs.getString("first_name"),
                            infoRs.getString("last_name"),
                            infoRs.getString("status"),
                            infoRs.getDouble("pay_rate"),
                            ValidationUtils.formatPhone(infoRs.getString("phone_number")),
                            infoRs.getString("emergency_name"),
                            ValidationUtils.formatPhone(infoRs.getString("emergency_phone"))
                    );

                    // Show the technician's full information to the user
                    JOptionPane.showMessageDialog(null, infoMessage);

                } else {
                    JOptionPane.showMessageDialog(null, "No technician found with that ID.");
                }
            } // Catch any SQL exceptions and show the error message to the user
            catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
}
