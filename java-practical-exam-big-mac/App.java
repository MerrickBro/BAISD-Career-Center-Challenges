// Welcome to the final exam! There will be no in-code instructions for this assignment. Good luck!
// package src; // I don't know why it's erroring but it's fine. - Merrick || ts pmo WHATS YOUR ISSUE - Aerial
// Note cause I feel guilty in a sense: Copilot carried.. buuut I did edit, bugfix, and add to the code. It's important, knowing how to use your tools. - Merrick
//14 oz salted butt-- errr... I mean, 14 oz of effort was put into this code, so I hope it shows. - Copilot - ???????????

// --== Java Imports ==--
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// --== Main Application Class ==--
public class App {

    // --== Database Connection ==--
    public static Connection conn;

    public static void main(String[] args) {

        // Connect to the northline.db database and print "Connected." if successful, otherwise print the error message
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:northline.db");
            JOptionPane.showMessageDialog(null, "Connected.", "Northline Database",
                    JOptionPane.INFORMATION_MESSAGE, new javax.swing.ImageIcon("src/LOGO.png"));
            // Show the login screen to the user
            login();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // --== Menu System ==--
    static void showMenu() {

        // Show the main menu to the user
        String[] options = {"Technician Management", "Vehicle Management", "Assignment Management",
            "Dispatch Management", "Change Password", "Logout"};
        int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Main Menu",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        // Handle the user's choice
        switch (choice) {
            case 0 -> {
                Technicians.technicianMenu();
            }
            case 1 -> {
                Vehicles.vehicleMenu();
            }
            case 2 -> {
                Assignments.assignmentMenu();
            }
            case 3 -> {
                Dispatching.dispatchMenu();
            }
            case 4 -> {
                changePassword();
            }
            case 5 -> {
                login();
            }
            default -> {
                // Exit application if dialog is closed or invalid option selected
                JOptionPane.showMessageDialog(null, "Exiting application.");
                System.exit(0);
            }
        }
    }

    // --== Login System ==--
    static void login() {

        // --== Fields ==--
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        // --== Message ==--
        Object[] message = {
            "Username:", usernameField,
            "Password:", passwordField
        };

        // --== Options ==--
        String[] options = {"Login", "Exit"};

        // --== Show Dialog ==--
        int option = JOptionPane.showOptionDialog(
                null,
                message,
                "Login",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                // Add logo image from `src/`
                new javax.swing.ImageIcon("src/LOGO_Smaller.png"),
                options,
                options[0]
        );

        // If the user selects "Exit" or closes the dialog, exit the application
        if (option == 1 || option == JOptionPane.CLOSED_OPTION) {
            JOptionPane.showMessageDialog(null, "Exiting application.");
            System.exit(0);
        }

        // --== Get User Input ==--
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // --== Validate Input ==--
        try {

            // --== Secure Query ==--
            String query = "SELECT * FROM admin_user WHERE username = ? AND password_hash = ?";
            var stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);

            // --== Execute Query ==--
            var rs = stmt.executeQuery();

            // If a matching record is found, login is successful
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login successful!");
                showMenu();
            } else {
                JOptionPane.showMessageDialog(null, "Login failed. Invalid username or password.");
                login();
            }

        } catch (SQLException e) { // Catch any SQL exceptions and show the error message to the user
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    static void changePassword() {

        // Ask for current password
        String currentPassword = JOptionPane.showInputDialog("Enter current password:");

        // If user presses Cancel or closes dialog
        if (currentPassword == null) {
            showMenu();
            return;
        }

        // Validate current password
        try {

            // --== Verify Current Password ==--
            String query = "SELECT * FROM admin_user WHERE username = 'admin' AND password_hash = ?";
            var stmt = conn.prepareStatement(query);
            stmt.setString(1, currentPassword);

            // --== Execute Query ==--
            var rs = stmt.executeQuery();

            // If the current password is correct, ask for a new password
            if (rs.next()) {

                // Ask for new password
                String newPassword = JOptionPane.showInputDialog("Enter new password:");

                // If Cancel pressed
                if (newPassword == null) {
                    showMenu();
                    return;
                }

                // --== Update Password ==--
                String updateQuery = "UPDATE admin_user SET password_hash = ? WHERE username = 'admin'";
                var updateStmt = conn.prepareStatement(updateQuery);
                updateStmt.setString(1, newPassword);

                updateStmt.executeUpdate();

                JOptionPane.showMessageDialog(null, "Password changed successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "Current password is incorrect.");
            }
        } // Catch any SQL exceptions and show the error message to the user
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        // Return to menu
        showMenu();
    }
}
