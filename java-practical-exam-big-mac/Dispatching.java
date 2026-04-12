
import java.awt.Font;
import java.awt.Frame;
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Dispatching {

    // --== Progress Dialog ==--
    private static JDialog progressDialog;   // Window that displays live dispatch updates
    private static JTextArea progressText;   // Text area inside dialog for status output

    // --== Dispatch System ==--
    public static void dispatchMenu() {

        // Show dispatch menu options
        String[] options = {"Dispatch Vehicle", "View Dispatches", "Back to Main Menu"};
        int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Dispatch System", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        // Handle selection
        switch (choice) {
            case 0 -> {
                dispatchVehicle();
            }
            case 1 -> {
                viewDispatches();
            }
            case 2 -> {
                App.showMenu();
            }
            default -> {
                // Exit if dialog closed or invalid
                JOptionPane.showMessageDialog(null, "Exiting application.");
                System.exit(0);
            }
        }
    }

    static void dispatchVehicle() {
        try {

            // --== Step 1: Fetch Vehicles ==--
            Statement stmt = App.conn.createStatement();
            String vehicleQuery = "SELECT vehicle_id, vehicle_name, fuel_capacity, current_fuel FROM vehicle;";
            var vehicleRs = stmt.executeQuery(vehicleQuery);

            // Build display list
            StringBuilder vehicleList = new StringBuilder("Vehicles:\n");
            while (vehicleRs.next()) {
                vehicleList.append(String.format(
                        "Vehicle ID: %s, Name: %s, Fuel Capacity: %d, Current Fuel: %d\n",
                        vehicleRs.getString("vehicle_id"),
                        vehicleRs.getString("vehicle_name"),
                        vehicleRs.getInt("fuel_capacity"),
                        vehicleRs.getInt("current_fuel")
                ));
            }

            // Input field for vehicle selection
            JTextField vehicleIdField = new JTextField();
            Object[] message = {
                vehicleList.toString(),
                "Enter the vehicle ID to dispatch:",
                vehicleIdField
            };

            // Show selection dialog
            int option = JOptionPane.showConfirmDialog(null, message, "Dispatch Vehicle", JOptionPane.OK_CANCEL_OPTION);
            if (option != JOptionPane.OK_OPTION) {
                dispatchMenu();
                return;
            }

            // Get selected vehicle ID
            String vehicleId = vehicleIdField.getText();

            // Confirmation before starting simulation
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Start dispatch simulation for this vehicle?\nThis will begin the mission timer.",
                    "Confirm Dispatch",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                dispatchMenu();
                return;
            }

            // --== Validation Query ==--
            String checkQuery = String.format("""
            SELECT v.vehicle_id, v.vehicle_name, v.fuel_capacity, v.current_fuel, COUNT(vta.employee_id) AS tech_count
            FROM vehicle v
            LEFT JOIN vehicle_technician_assignment vta ON v.vehicle_id = vta.vehicle_id
            WHERE v.vehicle_id = '%s'
            GROUP BY v.vehicle_id;
            """, vehicleId);

            var checkRs = stmt.executeQuery(checkQuery);

            // Ensure vehicle exists
            if (!checkRs.next()) {
                JOptionPane.showMessageDialog(null, "Vehicle not found.");
                dispatchMenu();
                return;
            }

            // Ensure technicians assigned
            if (checkRs.getInt("tech_count") == 0) {
                JOptionPane.showMessageDialog(null, "Vehicle has no assigned technicians. Cannot dispatch.");
                dispatchMenu();
                return;
            }

            // Extract vehicle data
            String vehicleName = checkRs.getString("vehicle_name");
            int fuelCapacity = checkRs.getInt("fuel_capacity");
            int currentFuel;

            // Handle potential null fuel value
            try {
                currentFuel = checkRs.getInt("current_fuel");
            } catch (SQLException ex) {
                currentFuel = fuelCapacity;
            }

            // --== Simulation Variables ==--
            final int[] speed = {0};
            final int[] progress = {100000}; // Distance remaining
            final int[] fuelRemaining = {currentFuel};
            final int[] startingFuel = {currentFuel};
            final String[] jobStatus = {"In Progress"};
            final int fuelBurn = 5;
            final int speedIncrement = 1;
            final boolean[] incident = {false};
            final int[] topSpeed = {0};

            // Countdown before dispatch starts
            final int[] countdown = {10};

            // --== Fuel Requirement Calculation ==--
            int outboundDistance = Math.max(0, progress[0] - 70000);
            int expectedSpeed = 60;
            int outboundTicks = (int) Math.ceil(outboundDistance / (double) expectedSpeed);
            int returnTicks = outboundTicks;
            int onSiteTicks = 30;
            int requiredFuel = (outboundTicks + onSiteTicks + returnTicks) * fuelBurn;

            // Block impossible trip
            if (requiredFuel > fuelCapacity) {
                JOptionPane.showMessageDialog(null, "Vehicle cannot complete this trip even with a full tank.\nRequired fuel: " + requiredFuel + " > capacity: " + fuelCapacity + "\nDispatch cancelled.");
                dispatchMenu();
                return;
            }

            // Block insufficient fuel
            if (fuelRemaining[0] < requiredFuel) {
                JOptionPane.showMessageDialog(null, "Insufficient fuel for safe dispatch.\nRequired fuel: " + requiredFuel + "\nCurrent fuel: " + fuelRemaining[0] + "\nDispatch cancelled.");
                dispatchMenu();
                return;
            }

            // --== Initialize Progress Dialog ==--
            try {
                if (progressDialog != null && progressDialog.isDisplayable()) {
                    progressDialog.dispose();
                }
            } catch (Exception ignored) {
            }

            // Create dialog UI
            progressDialog = new JDialog((Frame) null, "Dispatch Progress", false);
            progressDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            progressText = new JTextArea(6, 30);
            progressText.setEditable(false);
            progressText.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
            progressDialog.add(new JScrollPane(progressText));
            progressDialog.pack();
            progressDialog.setLocationRelativeTo(null);
            progressDialog.setVisible(true);

            // Timer for simulation ticks
            javax.swing.Timer timer = new javax.swing.Timer(100, null);

            // Clear existing listeners
            for (java.awt.event.ActionListener al : timer.getActionListeners()) {
                timer.removeActionListener(al);
            }

            // --== Countdown Phase ==--
            timer.addActionListener(e -> {
                if (countdown[0] > 0) {
                    String update = String.format(
                            "DISPATCHING: %s\nSpeed: 0\nTime Remaining: %d seconds\nFuel: %d\nStatus: %s\nDo not close this window.",
                            vehicleName, countdown[0], fuelRemaining[0], jobStatus[0]
                    );
                    progressText.setText(update);
                    progressDialog.repaint();
                    countdown[0]--;
                } else {

                    // Start outbound phase
                    timer.stop();
                    startOutboundTrip(timer, vehicleName, speed, progress, fuelRemaining, jobStatus, fuelBurn, speedIncrement, incident, topSpeed, startingFuel[0]);
                }
            });

            timer.start();

        } catch (SQLException e) {
            // Handle DB errors
            if (progressDialog != null) {
                progressDialog.setVisible(false);
            }
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    // --== Outbound Phase ==--
    private static void startOutboundTrip(javax.swing.Timer timer, String vehicleName, int[] speed, int[] progress, int[] fuelRemaining, String[] jobStatus, int fuelBurn, int speedIncrement, boolean[] incident, int[] topSpeed, int startingFuel) {

        jobStatus[0] = "Outbound"; // Update status

        final int[] tickCounter = {0};

        // Reset listeners
        for (java.awt.event.ActionListener al : timer.getActionListeners()) {
            timer.removeActionListener(al);
        }

        // Main outbound loop
        timer.addActionListener(e -> {

            // Continue while far from site and valid
            if (progress[0] > 70000 && fuelRemaining[0] > 0 && !incident[0]) {

                tickCounter[0]++;

                // Gradual acceleration
                if (tickCounter[0] % 3 == 0) {
                    speed[0] += speedIncrement;
                }

                // Apply movement and fuel burn
                progress[0] -= speed[0];
                fuelRemaining[0] = Math.max(0, fuelRemaining[0] - fuelBurn);
                topSpeed[0] = Math.max(topSpeed[0], speed[0]);

                // Random incident chance
                try {
                    double chance = 0.00025;
                    if (Math.random() < chance) {
                        String[] reasons = {"Flat tire", "Road closure", "Minor collision", "Mechanical failure"};
                        String reason = reasons[(int) (Math.random() * reasons.length)];

                        incident[0] = true;
                        timer.stop();
                        progressDialog.setVisible(false);

                        JOptionPane.showMessageDialog(null, "INCIDENT: " + reason + ". Dispatch failed.");
                        logDispatch(vehicleName, topSpeed[0], 100000 - progress[0], startingFuel, fuelRemaining[0], true, "Failed", reason);
                        dispatchMenu();
                        return;
                    }
                } catch (HeadlessException ignored) {
                }

                // Cap speed for safety
                if (progress[0] >= 70000) {
                    speed[0] = Math.min(speed[0], 65);
                }

                // Unsafe speed condition
                if (speed[0] > 65 && progress[0] >= 70000) {
                    incident[0] = true;
                    timer.stop();
                    progressDialog.setVisible(false);

                    JOptionPane.showMessageDialog(null, "INCIDENT: Vehicle operated unsafely. Dispatch failed.");
                    logDispatch(vehicleName, topSpeed[0], 100000 - progress[0], startingFuel, fuelRemaining[0], incident[0], "Failed", null);
                    dispatchMenu();
                    return;
                }

                // Update UI
                String update = String.format(
                        "OUTBOUND\nSpeed: %d\nDistance Remaining: %d\nFuel: %d\nStatus: %s\nDo not close this window.",
                        speed[0], progress[0], fuelRemaining[0], jobStatus[0]
                );

                progressText.setText(update);
                progressDialog.repaint();

            } else {

                // Transition conditions
                timer.stop();

                if (fuelRemaining[0] <= 0) {
                    progressDialog.setVisible(false);
                    JOptionPane.showMessageDialog(null, "FAILED: Vehicle ran out of fuel during outbound trip.");
                    logDispatch(vehicleName, topSpeed[0], 100000 - progress[0], startingFuel, fuelRemaining[0], false, "Failed", null);
                    dispatchMenu();
                    return;
                }

                // Move to on-site phase
                startOnSiteWork(timer, vehicleName, fuelRemaining[0], incident[0], topSpeed[0], startingFuel);
            }
        });

        timer.start();
    }

    // --== On-Site Phase ==--
    private static void startOnSiteWork(javax.swing.Timer timer, String vehicleName, int fuelRemaining, boolean incident, int topSpeed, int startingFuel) {

        final String jobStatus = "On-Site";
        final int[] onSiteTime = {30};

        for (java.awt.event.ActionListener al : timer.getActionListeners()) {
            timer.removeActionListener(al);
        }

        timer.addActionListener(e -> {

            if (onSiteTime[0] > 0) {

                // Update UI during work phase
                String update = String.format(
                        "ON-SITE\nSpeed: 0\nTime Remaining: %d seconds\nFuel: %d\nStatus: %s\nDo not close this window.",
                        onSiteTime[0], fuelRemaining, jobStatus
                );

                progressText.setText(update);
                progressDialog.repaint();
                onSiteTime[0]--;

            } else {

                // Move to return phase
                timer.stop();
                startReturnTrip(timer, vehicleName, fuelRemaining, incident, topSpeed, startingFuel);
            }
        });

        timer.start();
    }

    // --== Return Phase ==--
    private static void startReturnTrip(javax.swing.Timer timer, String vehicleName, int fuelRemaining, boolean incident, int topSpeed, int startingFuel) {

        final String jobStatus = "Returning";

        // Initialize return variables
        final int[] speed = {60};
        final int[] progress = {70000};
        final int[] fuelRef = {fuelRemaining};
        final boolean[] incidentRef = {incident};
        final int[] endingDistance = {0};
        final int[] tickCounter = {0};

        for (java.awt.event.ActionListener al : timer.getActionListeners()) {
            timer.removeActionListener(al);
        }

        timer.addActionListener(e -> {

            if (progress[0] < 100000 && fuelRef[0] > 0 && !incidentRef[0]) {

                // Slow down near destination
                if (progress[0] <= 10000) {
                    speed[0] = Math.max(0, speed[0] - 5);
                } else {
                    speed[0] = Math.max(50, speed[0] - 2);
                }

                tickCounter[0]++;
                progress[0] += speed[0];

                // Burn fuel periodically
                if (tickCounter[0] % 2 == 0) {
                    fuelRef[0] = Math.max(0, fuelRef[0] - 5);
                }

                // Random incident chance
                try {
                    double chance = 0.0001;
                    if (Math.random() < chance) {
                        String[] reasons = {"Flat tire", "Road closure", "Mechanical failure", "Unexpected obstruction"};
                        String reason = reasons[(int) (Math.random() * reasons.length)];

                        incidentRef[0] = true;
                        timer.stop();
                        progressDialog.setVisible(false);

                        JOptionPane.showMessageDialog(null, "INCIDENT: " + reason + ". Dispatch failed on return.");
                        logDispatch(vehicleName, topSpeed, 100000 - progress[0], startingFuel, fuelRef[0], true, "Failed", reason);
                        dispatchMenu();
                        return;
                    }
                } catch (HeadlessException ignored) {
                }

                // Cap speed far from base
                if (progress[0] >= 70000) {
                    speed[0] = Math.min(speed[0], 65);
                }

                // Unsafe condition
                if (speed[0] > 65 && progress[0] >= 70000) {
                    incidentRef[0] = true;
                    timer.stop();
                    progressDialog.setVisible(false);

                    JOptionPane.showMessageDialog(null, "INCIDENT: Vehicle operated unsafely on return. Dispatch failed.");
                    logDispatch(vehicleName, topSpeed, 100000 - progress[0], startingFuel, fuelRef[0], incidentRef[0], "Failed", null);
                    dispatchMenu();
                    return;
                }

                endingDistance[0] = 100000 - progress[0];

                // Update UI
                String update = String.format(
                        "RETURN\nSpeed: %d\nDistance Remaining: %d\nFuel: %d\nStatus: %s\nDo not close this window.",
                        speed[0], endingDistance[0], fuelRef[0], jobStatus
                );

                progressText.setText(update);
                progressDialog.repaint();

                // Completion condition
                if (progress[0] >= 100000) {
                    timer.stop();
                    progressDialog.setVisible(false);

                    JOptionPane.showMessageDialog(null, "DISPATCH COMPLETE: Vehicle returned safely!\nFuel Remaining: " + fuelRef[0]);
                    logDispatch(vehicleName, topSpeed, 0, startingFuel, fuelRef[0], incidentRef[0], "Completed", null);
                    dispatchMenu();
                }

            } else {

                // Handle failure or completion fallback
                timer.stop();
                progressDialog.setVisible(false);

                if (incidentRef[0]) {
                    JOptionPane.showMessageDialog(null, "INCIDENT: Vehicle operated unsafely on return. Dispatch failed.");
                    logDispatch(vehicleName, topSpeed, endingDistance[0], startingFuel, fuelRef[0], incidentRef[0], "Failed", null);
                } else if (fuelRef[0] <= 0) {
                    JOptionPane.showMessageDialog(null, "FAILED: Vehicle ran out of fuel on return.");
                    logDispatch(vehicleName, topSpeed, endingDistance[0], startingFuel, fuelRef[0], false, "Failed", null);
                } else {
                    JOptionPane.showMessageDialog(null, "DISPATCH COMPLETE: Vehicle returned safely!\nFuel Remaining: " + fuelRef[0]);
                    logDispatch(vehicleName, topSpeed, 0, startingFuel, fuelRef[0], incidentRef[0], "Completed", null);
                }

                dispatchMenu();
            }
        });

        timer.start();
    }

    // --== Logging ==--
    static void logDispatch(String vehicleName, int topSpeed, int endingDistance, int startingFuel, int endingFuel, boolean incidentOccurred, String finalStatus, String recordedIncidentOverride) {
        try {

            // Get vehicle ID from name
            Statement stmt = App.conn.createStatement();
            String vehicleIdQuery = String.format("SELECT vehicle_id FROM vehicle WHERE vehicle_name = '%s';", vehicleName);
            var idRs = stmt.executeQuery(vehicleIdQuery);

            if (!idRs.next()) {
                JOptionPane.showMessageDialog(null, "Error: Vehicle not found for logging.");
                return;
            }

            int vehicleId = idRs.getInt("vehicle_id");

            // Get assigned technicians string
            String technicians = getAssignedTechnicians(vehicleName);

            // Determine incident text
            String recordedIncident;
            if (recordedIncidentOverride != null) {
                recordedIncident = recordedIncidentOverride;
            } else if (incidentOccurred) {
                recordedIncident = "Unsafe operation";
            } else if (endingFuel <= 0 && !incidentOccurred) {
                recordedIncident = "Out of fuel";
            } else {
                recordedIncident = null;
            }

            // Sanitize values for SQL
            String safeTechnicians = technicians == null ? "" : technicians.replace("'", "''");
            String incidentValue = recordedIncident == null ? "NULL" : ("'" + recordedIncident.replace("'", "''") + "'");

            // Insert log
            String insertQuery = String.format(
                    "INSERT INTO dispatch_log (vehicle_id, technicians, starting_fuel, top_speed, ending_distance, ending_fuel, final_status, incident_occurred, recorded_incident) VALUES (%d, '%s', %d, %d, %d, %d, '%s', %b, %s);",
                    vehicleId, safeTechnicians, startingFuel, topSpeed, endingDistance, endingFuel, finalStatus, incidentOccurred, incidentValue
            );

            stmt.executeUpdate(insertQuery);

            // Update vehicle fuel after dispatch
            try {
                stmt.executeUpdate(String.format("UPDATE vehicle SET current_fuel = %d WHERE vehicle_id = %d;", endingFuel, vehicleId));
            } catch (SQLException ignored) {
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error logging dispatch: " + e.getMessage());
        }
    }

    // --== Fetch Assigned Technicians ==--
    static String getAssignedTechnicians(String vehicleName) {
        try {
            Statement stmt = App.conn.createStatement();

            String query = String.format("""
                SELECT t.first_name, t.last_name
                FROM technician t
                JOIN vehicle_technician_assignment vta ON t.employee_id = vta.employee_id
                JOIN vehicle v ON vta.vehicle_id = v.vehicle_id
                WHERE v.vehicle_name = '%s';
                """, vehicleName);

            var rs = stmt.executeQuery(query);

            StringBuilder technicians = new StringBuilder();

            while (rs.next()) {
                technicians.append(rs.getString("first_name"))
                        .append(" ")
                        .append(rs.getString("last_name"))
                        .append(", ");
            }

            return technicians.length() > 0
                    ? technicians.substring(0, technicians.length() - 2)
                    : "None";

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error fetching technicians: " + e.getMessage());
            return "Error";
        }
    }

    // --== View Dispatch Logs ==--
    static void viewDispatches() {

        // Loop for repeated viewing
        while (true) {
            try {

                Statement stmt = App.conn.createStatement();

                // Fetch dispatch list
                String listQuery = """
                    SELECT dl.log_id, v.vehicle_name, dl.final_status
                    FROM dispatch_log dl
                    JOIN vehicle v ON dl.vehicle_id = v.vehicle_id
                    ORDER BY dl.log_id DESC;
                    """;

                var rs = stmt.executeQuery(listQuery);

                StringBuilder list = new StringBuilder("Dispatches:\n");
                boolean any = false;

                while (rs.next()) {
                    any = true;
                    list.append(String.format("Log ID: %d, Vehicle: %s, Status: %s\n",
                            rs.getInt("log_id"), rs.getString("vehicle_name"), rs.getString("final_status")
                    ));
                }

                // No logs case
                if (!any) {
                    JOptionPane.showMessageDialog(null, "No dispatch logs found.");
                    dispatchMenu();
                    return;
                }

                JTextField logIdField = new JTextField();

                Object[] message = {
                    list.toString(),
                    "Enter the Log ID to view details:",
                    logIdField
                };

                int option = JOptionPane.showConfirmDialog(null, message, "View Dispatches", JOptionPane.OK_CANCEL_OPTION);

                if (option != JOptionPane.OK_OPTION) {
                    dispatchMenu();
                    return;
                }

                String logId = logIdField.getText();

                // Validate numeric ID
                try {
                    Integer.valueOf(logId);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid Log ID. Please enter a valid integer.");
                    continue;
                }

                // Fetch detailed record
                String detailQuery = String.format("SELECT dl.*, v.vehicle_name FROM dispatch_log dl JOIN vehicle v ON dl.vehicle_id = v.vehicle_id WHERE dl.log_id = %s;", logId);
                var detailRs = stmt.executeQuery(detailQuery);

                if (!detailRs.next()) {
                    JOptionPane.showMessageDialog(null, "No dispatch found with that Log ID.");
                    continue;
                }

                // Handle null incident
                String recordedIncident = detailRs.getString("recorded_incident") == null
                        ? "none"
                        : detailRs.getString("recorded_incident");

                // Build detail message
                String details = String.format(
                        "Log ID: %d\nVehicle: %s\nTechnicians: %s\nTop Speed: %d\nEnding Distance: %d\nStarting Fuel: %d\nEnding Fuel: %d\nIncident Occurred: %b\nRecorded Incident: %s\nFinal Status: %s",
                        detailRs.getInt("log_id"),
                        detailRs.getString("vehicle_name"),
                        detailRs.getString("technicians"),
                        detailRs.getInt("top_speed"),
                        detailRs.getInt("ending_distance"),
                        detailRs.getInt("starting_fuel"),
                        detailRs.getInt("ending_fuel"),
                        detailRs.getBoolean("incident_occurred"),
                        recordedIncident,
                        detailRs.getString("final_status")
                );

                // Show details
                JOptionPane.showMessageDialog(null, details, "Dispatch Details", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
                dispatchMenu();
                return;
            }
        }
    }
}
