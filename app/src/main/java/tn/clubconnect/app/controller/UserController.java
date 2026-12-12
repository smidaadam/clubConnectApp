
package tn.clubconnect.app.controller;
import tn.clubconnect.app.security.PasswordUtils;
import tn.clubconnect.app.dao.UserDAO;
import tn.clubconnect.app.model.User;

public class   UserController {

    private final UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    // Register a new user
    public String registerUser(String fullName, String email,
                               String password, String role) {

        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "All fields are required";
        }

        if (!email.contains("@")) {
            return "Invalid email address";
        }

        if (password.length() < 8) {
            return "Password must contain at least 8 characters";
        }

        // Public registration only creates MEMBER accounts
        if (!"MEMBER".equals(role)) {
            return "Invalid registration role";
        }

        if (userDAO.getUserByEmail(email.trim()) != null) {
            return "Email already registered";
        }

        String hashedPassword = PasswordUtils.hashPassword(password);

        User user = new User(
                0,
                fullName.trim(),
                email.trim(),
                hashedPassword,
                "MEMBER"
        );

        boolean inserted = userDAO.insertUser(user);

        return inserted ? "Registration successful!" : "Registration failed";
    }

    public User loginUser(String email, String password) {

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {
            return null;
        }

        User user = userDAO.getUserByEmail(email.trim());

        if (user == null) {
            return null;
        }

        boolean passwordCorrect = PasswordUtils.verifyPassword(
                password,
                user.getPassword()
        );

        return passwordCorrect ? user : null;
    }

    // Create an administrator account through controlled provisioning
    public String createAdminUser(
            String  fullName,
            String email,
            String password) {

        // 1. Validate input fields
        if (fullName == null || email == null || password == null ||
                fullName.trim().isEmpty() ||
                email.trim().isEmpty() ||
                password.isEmpty()) {

            return "All fields are required";
        }

        // 2. Validate email
        if (!email.contains("@")) {
            return "Invalid email address";
        }

        // 3. Validate password
        if (password.length() < 8) {
            return "Password must contain at least 8 characters";
        }

        // 4. Prevent duplicate accounts
        if (userDAO.getUserByEmail(email.trim()) != null) {
            return "Email already registered";
        }

        // 5. Hash the password
        String hashedPassword = PasswordUtils.hashPassword(password);

        // 6. Create an ADMIN user
        User admin = new User(
                0,
                fullName.trim(),
                email.trim(),
                hashedPassword,
                "ADMIN"
        );

        // 7. Save administrator in SQLite
        boolean inserted = userDAO.insertUser(admin);

        return inserted
                ? "Administrator created successfully!"
                : "Administrator creation failed";
    }

    // UPDATE USER PROFILE
    public String updateUserProfile(int userId, String fullName, String email) {

        // Validate inputs
        if (userId <= 0 || fullName == null || email == null ||
                fullName.trim().isEmpty() || email.trim().isEmpty()) {

            return "All fields are required";
        }

        // Validate email
        if (!email.trim().contains("@")) {
            return "Invalid email address";
        }

        // Check whether another account already uses this email
        User existingUser = userDAO.getUserByEmail(email.trim());

        if (existingUser != null && existingUser.getId() != userId) {
            return "Email already registered";
        }

        // Update database
        boolean updated = userDAO.updateUserProfile(
                userId,
                fullName.trim(),
                email.trim()
        );

        return updated
                ? "Profile updated successfully!"
                : "Profile update failed";
    }

}
