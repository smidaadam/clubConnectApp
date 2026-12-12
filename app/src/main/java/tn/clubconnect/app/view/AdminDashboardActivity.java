
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import tn.clubconnect.app.R;
import tn.clubconnect.app.security.SessionManager;
import tn.clubconnect.app.view.ManageEventsActivity;
public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvAdminWelcome;

    private Button btnManageEvents;
    private Button btnRegistrations;
    private Button btnAttendance;
    private Button btnAnnouncements;
    private Button btnAdminProfile;
    private Button btnAdminLogout;

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Display the Admin Dashboard layout
        setContentView(R.layout.activity_admin_dashboard);

        // Initialize SessionManager
        sessionManager = new SessionManager(this);

        // Connect Java variables to XML views
        tvAdminWelcome = findViewById(R.id.tvAdminWelcome);

        btnManageEvents = findViewById(R.id.btnManageEvents);
        btnManageEvents.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    ManageEventsActivity.class
            );

            startActivity(intent);
        });
        // Open registration management
// Initialize the registration button first
        btnRegistrations = findViewById(R.id.btnRegistrations);

// Then attach its click listener
        btnRegistrations.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    AdminRegistrationsActivity.class
            );

            startActivity(intent);
        });
        btnAttendance = findViewById(R.id.btnAttendance);
        btnAttendance.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    AdminAttendanceActivity.class
            );

            startActivity(intent);
        });
        btnAnnouncements = findViewById(R.id.btnAnnouncements);
        btnAdminProfile = findViewById(R.id.btnAdminProfile);
        btnAdminLogout = findViewById(R.id.btnAdminLogout);

        // Display the administrator's name
        tvAdminWelcome.setText(
                "Welcome, " + sessionManager.getFullName() + "!"
        );

        // Logout
        btnAdminLogout.setOnClickListener(v -> {

            // Clear the saved session
            sessionManager.logout();

            // Open LoginActivity
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);

            // Close AdminDashboardActivity
            finish();
        });
    }
    public void logoutAdmin(View view) {

        SessionManager sessionManager = new SessionManager(this);
        sessionManager.logout();

        Intent intent = new Intent(
                AdminDashboardActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}
