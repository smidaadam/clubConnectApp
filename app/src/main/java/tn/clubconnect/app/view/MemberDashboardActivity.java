
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.R;
import tn.clubconnect.app.security.SessionManager;

public class MemberDashboardActivity extends AppCompatActivity {

    private TextView tvDashboardWelcome;
    private Button btnEvents;
    private Button btnMyRegistrations;
    private Button btnAnnouncements;
    private Button btnMyProfile;
    private Button btnLogout;

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_dashboard);

        // Initialize session manager
        sessionManager = new SessionManager(this);

        // Connect XML components
        tvDashboardWelcome = findViewById(R.id.tvDashboardWelcome);
        btnEvents = findViewById(R.id.btnEvents);
        btnMyRegistrations = findViewById(R.id.btnMyRegistrations);
        btnAnnouncements = findViewById(R.id.btnAnnouncements);
        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnLogout = findViewById(R.id.btnLogout);

        // Display current user's name
        String fullName = sessionManager.getFullName();
        tvDashboardWelcome.setText("Welcome, " + fullName + "!");
        // Open available events
        btnEvents.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MemberDashboardActivity.this,
                    MemberEventsActivity.class
            );

            startActivity(intent);
        });
        // Open member's registrations
        btnMyRegistrations.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MemberDashboardActivity.this,
                    MyRegistrationsActivity.class
            );

            startActivity(intent);
        });

        // Open member profile
        btnMyProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MemberDashboardActivity.this,
                    MyProfileActivity.class
            );

            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            // 1. Clear the saved user session
            sessionManager.logout();

            // 2. Create an Intent to open LoginActivity
            Intent intent = new Intent(
                    MemberDashboardActivity.this,
                    LoginActivity.class
            );

            // 3. Open the Login screen
            startActivity(intent);

            // 4. Close the dashboard
            finish();
        });
    }

    private void logout() {
        sessionManager.logout();
        finish();
    }
}
