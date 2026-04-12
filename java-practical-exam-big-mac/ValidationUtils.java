
import javax.swing.JOptionPane;

public class ValidationUtils {

    // --== Validation Methods ==--
    // Normalize phone input by stripping non-digits and validating length
    static String normalizePhone(String phone) {

        // Handle null input
        if (phone == null) {
            showError("Phone number is required.");
            Technicians.addTechnician();
            return "";
        }

        // Remove all non-digit characters
        String digits = phone.replaceAll("\\D", "");

        // Ensure exactly 10 digits
        if (digits.length() != 10) {
            showError(digits + "Phone number must contain exactly 10 digits");
            Technicians.addTechnician();
        }

        // Return clean 10-digit string (e.g., 9897460412)
        return digits;
    }

    // Format a 10-digit number into (XXX) XXX-XXXX
    static String formatPhone(String digits) {

        // Prevent crashes from null DB values
        if (digits == null) {
            return "";
        }

        // Strip non-digits again just in case
        digits = digits.replaceAll("\\D", "");

        // Validate length before formatting
        if (digits.length() != 10) {
            showError(digits + "Phone number must contain exactly 10 digits");
            Technicians.addTechnician();
        }

        // Format into readable phone number
        return String.format("(%s) %s-%s",
                digits.substring(0, 3),
                digits.substring(3, 6),
                digits.substring(6));
    }

    // Show error dialog
    static void showError(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    // Check if a string is null or empty after trimming
    static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Validate technician input fields
    static boolean validateTechnicianData(String firstName, String lastName,
            double payRate, String phone,
            String emergencyName, String emergencyPhone) {

        // First name required
        if (isBlank(firstName)) {
            showError("First Name cannot be blank.");
            return false;
        }

        // Last name required
        if (isBlank(lastName)) {
            showError("Last Name cannot be blank.");
            return false;
        }

        // Pay rate must not be negative
        if (payRate < 0) {
            showError("Pay Rate must be non-negative.");
            return false;
        }

        // Validate main phone number
        try {
            normalizePhone(phone);
        } catch (IllegalArgumentException e) {
            showError("Phone Number: " + e.getMessage());
            return false;
        }

        // Emergency contact name required
        if (isBlank(emergencyName)) {
            showError("Emergency Contact Name cannot be blank.");
            return false;
        }

        // Validate emergency phone number
        try {
            normalizePhone(emergencyPhone);
        } catch (IllegalArgumentException e) {
            showError("Emergency Contact Phone: " + e.getMessage());
            return false;
        }

        return true;
    }

    // Validate vehicle input fields
    static boolean validateVehicleData(String vehicleName, int fuelCapacity) {

        // Vehicle name required
        if (isBlank(vehicleName)) {
            showError("Vehicle Name cannot be blank.");
            return false;
        }

        // Fuel capacity must be positive
        if (fuelCapacity <= 0) {
            showError("Fuel Capacity must be greater than 0.");
            return false;
        }

        return true;
    }
}
