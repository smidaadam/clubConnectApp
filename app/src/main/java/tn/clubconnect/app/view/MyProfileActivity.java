
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.R;
import tn.clubconnect.app.security.SessionManager;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.UserDAO;
import tn.clubconnect.app.controller.UserController;

public class MyProfileActivity extends AppCompatActivity {

    private EditText etProfileName;
    private EditText etProfileEmail;
    private TextView tvProfileRole;
    private Button btnSaveProfile;

    private SessionManager sessionManager;
    private UserController userController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);

        // Connect XML elements
        etProfileName = findViewById(R.id.etProfileName);
        etProfileEmail = findViewById(R.id.etProfileEmail);
        tvProfileRole = findViewById(R.id.tvProfileRole);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        // Initialize session
        sessionManager = new SessionManager(this);

        // Initialize database and controller
        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        UserDAO userDAO = new UserDAO(databaseHelper);
        userController = new UserController(userDAO);

        // Display current user information
        etProfileName.setText(sessionManager.getFullName());
        etProfileEmail.setText(sessionManager.getEmail());
        tvProfileRole.setText(sessionManager.getRole());

        // Save profile changes
        btnSaveProfile.setOnClickListener(v -> {

            int userId = sessionManager.getUserId();

            String fullName = etProfileName.getText().toString().trim();
            String email = etProfileEmail.getText().toString().trim();

            String result = userController.updateUserProfile(
                    userId,
                    fullName,
                    email
            );


            if (result.equals("Profile updated successfully!")) {

                // Update the logged-in user's session
                sessionManager.updateUserInfo(fullName, email);

                Toast.makeText(
                        this,
                        "Profile updated successfully!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        result,
                        Toast.LENGTH_SHORT
                ).show();
            }

        });
    }
}
