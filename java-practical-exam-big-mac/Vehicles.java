
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Vehicles {

    // --== Vehicle Management ==--
    static void vehicleMenu() {

        // Display vehicle management options
        String[] options = {"Add Vehicle", "Delete Vehicle", "View Vehicles", "Update Vehicle", "Fuel Vehicle", "Back to Main Menu"};
        int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Vehicle Management", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        // Handle user selection
        switch (choice) {
            case 0 -> {
                addVehicle();
            }
            case 1 -> {
                deleteVehicle();
            }
            case 2 -> {
                viewVehicles();
            }
            case 3 -> {
                updateVehicle();
            }
            case 4 -> {
                fuelVehicle();
            }
            case 5 -> {
                App.showMenu();
            }
            default -> {
                // Exit application if dialog closed or invalid option
                JOptionPane.showMessageDialog(null, "Exiting application.");
                System.exit(0);
            }
        }
    }

    static void addVehicle() {

        // --== Input Fields ==--
        JTextField vehicleNameField = new JTextField();
        JTextField fuelCapacityField = new JTextField();

        // Dialog content
        Object[] message = {
            "Vehicle Name:", vehicleNameField,
            "Fuel Capacity:", fuelCapacityField
        };

        // Show input dialog
        int option = JOptionPane.showConfirmDialog(null, message, "Add Vehicle", JOptionPane.OK_CANCEL_OPTION);

        // If cancelled, return to menu
        if (option != JOptionPane.OK_OPTION) {
            vehicleMenu();
            return;
        }

        try {

            // --== Get Input ==--
            String vehicleName = vehicleNameField.getText();
            int fuelCapacity;

            // Parse fuel capacity safely
            try {
                fuelCapacity = Integer.parseInt(fuelCapacityField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Fuel Capacity must be a valid number.");
                addVehicle();
                return;
            }

            // Validate input data
            if (!ValidationUtils.validateVehicleData(vehicleName, fuelCapacity)) {
                addVehicle();
                return;
            }

            // --== Insert Query ==--
            Statement stmt = App.conn.createStatement();
            String query = String.format(
                    "INSERT INTO vehicle (vehicle_name, fuel_capacity) VALUES ('%s', %d);",
                    vehicleName, fuelCapacity
            );

            // Execute insert
            stmt.executeUpdate(query);

            // Set current fuel to full capacity if not already set
            try {
                stmt.executeUpdate("UPDATE vehicle SET current_fuel = fuel_capacity WHERE current_fuel IS NULL;");
            } catch (SQLException ignored) {
            }

            // Success message
            JOptionPane.showMessageDialog(null, "Vehicle added successfully.");

        } catch (HeadlessException | NumberFormatException | SQLException e) {
            // Catch all errors and display message
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        vehicleMenu();
    }

    static void deleteVehicle() {

        try {

            // --== Fetch Vehicles ==--
            Statement stmt = App.conn.createStatement();
            String query = "SELECT vehicle_id, vehicle_name FROM vehicle;";
            var rs = stmt.executeQuery(query);

            // Build display list
            StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
            while (rs.next()) {
                vehicleList.append(String.format(
                        "Vehicle ID: %s, Name: %s\n",
                        rs.getString("vehicle_id"),
                        rs.getString("vehicle_name")
                ));
            }

            // Input field for vehicle ID
            JTextField vehicleIdField = new JTextField();

            // Dialog content
            Object[] message = {
                vehicleList.toString(),
                "Enter the vehicle ID to delete:",
                vehicleIdField
            };

            // Show dialog
            int option = JOptionPane.showConfirmDialog(null, message, "Delete Vehicle", JOptionPane.OK_CANCEL_OPTION);

            // Cancel handling
            if (option != JOptionPane.OK_OPTION) {
                vehicleMenu();
                return;
            }

            // Get vehicle ID
            String vehicleId = vehicleIdField.getText();

            // Confirmation for destructive action
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "This will permanently delete the vehicle.\nContinue?",
                    "Confirm Vehicle Deletion",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                vehicleMenu();
                return;
            }

            // --== Delete Query ==--
            String deleteQuery = String.format(
                    "DELETE FROM vehicle WHERE vehicle_id = '%s';",
                    vehicleId
            );

            int rows = stmt.executeUpdate(deleteQuery);

            // Feedback based on result
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Vehicle deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No vehicle found with that ID.");
            }

        } catch (SQLException e) {
            // Handle SQL errors
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        vehicleMenu();
    }

    static void updateVehicle() {

        try {

            // --== Fetch Vehicles ==--
            Statement stmt = App.conn.createStatement();
            String query = "SELECT vehicle_id, vehicle_name FROM vehicle;";
            var rs = stmt.executeQuery(query);

            // Build list
            StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
            while (rs.next()) {
                vehicleList.append(String.format(
                        "Vehicle ID: %s, Name: %s\n",
                        rs.getString("vehicle_id"),
                        rs.getString("vehicle_name")
                ));
            }

            // Input field for vehicle ID
            JTextField vehicleIdField = new JTextField();

            // Dialog content
            Object[] message = {
                vehicleList.toString(),
                "Enter the vehicle ID to update:",
                vehicleIdField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Update Vehicle", JOptionPane.OK_CANCEL_OPTION);

            // Cancel handling
            if (option != JOptionPane.OK_OPTION) {
                vehicleMenu();
                return;
            }

            String vehicleId = vehicleIdField.getText();

            // --== Load Existing Data ==--
            JTextField vehicleNameField = new JTextField();
            JTextField fuelCapacityField = new JTextField();

            // Query existing vehicle
            String infoQuery = String.format(
                    "SELECT * FROM vehicle WHERE vehicle_id = '%s';",
                    vehicleId
            );

            var infoRs = stmt.executeQuery(infoQuery);

            // Validate existence
            if (!infoRs.next()) {
                JOptionPane.showMessageDialog(null, "No vehicle found with that ID.");
                vehicleMenu();
                return;
            }

            // Populate fields with current values
            vehicleNameField.setText(infoRs.getString("vehicle_name"));
            fuelCapacityField.setText(String.valueOf(infoRs.getInt("fuel_capacity")));

            // Update form
            Object[] updateMessage = {
                "Vehicle Name:", vehicleNameField,
                "Fuel Capacity:", fuelCapacityField
            };

            option = JOptionPane.showConfirmDialog(null, updateMessage, "Update Vehicle", JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                vehicleMenu();
                return;
            }

            // Get updated values
            String vehicleName = vehicleNameField.getText();
            int fuelCapacity;

            // Parse capacity
            try {
                fuelCapacity = Integer.parseInt(fuelCapacityField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Fuel Capacity must be a valid number.");
                updateVehicle();
                return;
            }

            // Validate input
            if (!ValidationUtils.validateVehicleData(vehicleName, fuelCapacity)) {
                updateVehicle();
                return;
            }

            // --== Update Query ==--
            String updateQuery = String.format(
                    "UPDATE vehicle SET vehicle_name='%s', fuel_capacity=%d WHERE vehicle_id='%s';",
                    vehicleName, fuelCapacity, vehicleId
            );

            stmt.executeUpdate(updateQuery);

            // --== Clamp Fuel ==--
            // Ensure current fuel does not exceed new capacity
            stmt.executeUpdate(String.format(
                    "UPDATE vehicle SET current_fuel = fuel_capacity WHERE vehicle_id='%s' AND current_fuel > fuel_capacity;",
                    vehicleId
            ));

            // Success message
            JOptionPane.showMessageDialog(null, "Vehicle updated successfully.");

        } catch (HeadlessException | NumberFormatException | SQLException e) {
            // Handle all errors
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        vehicleMenu();
    }

    static void viewVehicles() {

        // Loop to allow repeated viewing
        while (true) {
            try {

                // --== Fetch Vehicles ==--
                Statement stmt = App.conn.createStatement();
                String query = "SELECT vehicle_id, vehicle_name FROM vehicle;";
                var rs = stmt.executeQuery(query);

                // Build display list
                StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
                while (rs.next()) {
                    vehicleList.append(String.format(
                            "Vehicle ID: %s, Name: %s\n",
                            rs.getString("vehicle_id"),
                            rs.getString("vehicle_name")
                    ));
                }

                JTextField vehicleIdField = new JTextField();

                Object[] message = {
                    vehicleList.toString(),
                    "Enter the vehicle ID to view full information:",
                    vehicleIdField
                };

                int option = JOptionPane.showConfirmDialog(null, message, "View Vehicles", JOptionPane.OK_CANCEL_OPTION);

                if (option != JOptionPane.OK_OPTION) {
                    vehicleMenu();
                    return;
                }

                String vehicleId = vehicleIdField.getText();

                // --== Fetch Full Info ==--
                String infoQuery = String.format(
                        "SELECT * FROM vehicle WHERE vehicle_id='%s';",
                        vehicleId
                );

                var infoRs = stmt.executeQuery(infoQuery);

                if (infoRs.next()) {

                    // Build detailed info message
                    String infoMessage = String.format(
                            """
                            Vehicle ID: %s
                            Name: %s
                            Fuel Capacity: %d
                            Fuel Remaining: %d
                            """,
                            infoRs.getString("vehicle_id"),
                            infoRs.getString("vehicle_name"),
                            infoRs.getInt("fuel_capacity"),
                            infoRs.getInt("current_fuel")
                    );

                    JOptionPane.showMessageDialog(null, infoMessage);

                } else {
                    JOptionPane.showMessageDialog(null, "No vehicle found with that ID.");
                }

            } catch (SQLException e) {
                // Handle SQL errors
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }

    static void fuelVehicle() {
        try {

            // --== Fetch Vehicles ==--
            Statement stmt = App.conn.createStatement();
            String query = "SELECT vehicle_id, vehicle_name, fuel_capacity, current_fuel FROM vehicle;";
            var rs = stmt.executeQuery(query);

            // Build display list
            StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
            while (rs.next()) {
                vehicleList.append(String.format(
                        "Vehicle ID: %s, Name: %s, Capacity: %d, Current Fuel: %d\n",
                        rs.getString("vehicle_id"),
                        rs.getString("vehicle_name"),
                        rs.getInt("fuel_capacity"),
                        rs.getInt("current_fuel")
                ));
            }

            JTextField vehicleIdField = new JTextField();

            Object[] message = {
                vehicleList.toString(),
                "Enter the vehicle ID to fuel:",
                vehicleIdField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Fuel Vehicle", JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                vehicleMenu();
                return;
            }

            String vehicleId = vehicleIdField.getText();

            // --== Fetch Current Fuel Data ==--
            String infoQuery = String.format("SELECT fuel_capacity, current_fuel FROM vehicle WHERE vehicle_id='%s';", vehicleId);
            var infoRs = stmt.executeQuery(infoQuery);

            if (!infoRs.next()) {
                JOptionPane.showMessageDialog(null, "No vehicle found with that ID.");
                vehicleMenu();
                return;
            }

            int capacity = infoRs.getInt("fuel_capacity");
            int current = infoRs.getInt("current_fuel");

            // Fuel options
            String[] opts = {"Refuel to Full", "Set Amount", "Cancel"};

            int choice = JOptionPane.showOptionDialog(null,
                    String.format("Vehicle %s capacity %d, current %d. Choose action:", vehicleId, capacity, current),
                    "Fuel Options",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opts,
                    opts[0]
            );

            // Refuel to full
            if (choice == 0) {
                stmt.executeUpdate(String.format("UPDATE vehicle SET current_fuel=%d WHERE vehicle_id='%s';", capacity, vehicleId));
                JOptionPane.showMessageDialog(null, "Vehicle refueled to full.");

                // Set specific amount
            } else if (choice == 1) {
                String amtStr = JOptionPane.showInputDialog("Enter fuel amount (0 - " + capacity + "): ");

                if (amtStr == null) {
                    vehicleMenu();
                    return;
                }

                int amt = Integer.parseInt(amtStr);

                // Validate range
                if (amt < 0 || amt > capacity) {
                    JOptionPane.showMessageDialog(null, "Invalid amount.");
                    vehicleMenu();
                    return;
                }

                stmt.executeUpdate(String.format("UPDATE vehicle SET current_fuel=%d WHERE vehicle_id='%s';", amt, vehicleId));
                JOptionPane.showMessageDialog(null, "Fuel updated.");
            }

        } catch (SQLException | NumberFormatException e) {
            // Handle errors
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        vehicleMenu();
    }
}
