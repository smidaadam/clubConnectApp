
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.model.Event;

import tn.clubconnect.app.dao.RegistrationDAO;
import tn.clubconnect.app.controller.RegistrationController;
import tn.clubconnect.app.security.SessionManager;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import tn.clubconnect.app.utils.NotificationHelper;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
public class MemberEventsActivity extends AppCompatActivity {

    private LinearLayout layoutMemberEvents;
    private TextView tvNoEvents;

    private EventController eventController;
    private RegistrationController registrationController;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_events);

        // Connect XML components
        layoutMemberEvents = findViewById(R.id.layoutMemberEvents);
        tvNoEvents = findViewById(R.id.tvNoEvents);

        // Initialize database architecture
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

        EventDAO eventDAO = new EventDAO(databaseHelper);
        eventController = new EventController(eventDAO);

        // Initialize registration system
        RegistrationDAO registrationDAO = new RegistrationDAO(databaseHelper);
        registrationController = new RegistrationController(registrationDAO);

        // Access the logged-in member's session
        sessionManager = new SessionManager(this);
// Create notification channel
        NotificationHelper.createNotificationChannel(this);

// Request notification permission
        requestNotificationPermission();
        // Display available events
        displayEvents();
    }
    private void requestNotificationPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{
                                Manifest.permission.POST_NOTIFICATIONS
                        },
                        100
                );
            }
        }
    }
    private void displayEvents() {

        List<Event> events = eventController.getAllEvents();

        layoutMemberEvents.removeAllViews();

        if (events.isEmpty()) {
            tvNoEvents.setVisibility(TextView.VISIBLE);
            return;
        }

        tvNoEvents.setVisibility(TextView.GONE);

        for (Event event : events) {

            // Display event information
            TextView eventDetails = new TextView(this);

            String details =
                    event.getTitle() + "\n\n" +
                            "Description: " + event.getDescription() + "\n" +
                            "Date: " + event.getDate() + "\n" +
                            "Time: " + event.getTime() + "\n" +
                            "Location: " + event.getLocation();

            eventDetails.setText(details);
            eventDetails.setTextSize(16);
            eventDetails.setTextColor(0xFF202124);
            eventDetails.setPadding(32, 32, 32, 32);
            eventDetails.setBackgroundColor(0xFFFFFFFF);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 24);
            eventDetails.setLayoutParams(params);

            // Create registration button
            Button btnRegister = new Button(this);

            int userId = sessionManager.getUserId();

            // Check whether the member is already registered
            if (registrationController.isUserRegistered(userId, event.getId())) {
                btnRegister.setText("Registered");
                btnRegister.setEnabled(false);
            } else {
                btnRegister.setText("Register");
                btnRegister.setEnabled(true);
            }

            // Handle registration
            btnRegister.setOnClickListener(v -> {

                int currentUserId = sessionManager.getUserId();
                int eventId = event.getId();

                boolean success = registrationController.registerMember(
                        currentUserId,
                        eventId
                );

                if (success) {

                    Toast.makeText(
                            this,
                            "Registration successful!",
                            Toast.LENGTH_SHORT
                    ).show();
// Show registration notification
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                            ContextCompat.checkSelfPermission(
                                    this,
                                    Manifest.permission.POST_NOTIFICATIONS
                            ) == PackageManager.PERMISSION_GRANTED) {

                        NotificationHelper.showRegistrationNotification(
                                this,
                                event.getTitle()
                        );
                    }
                    // Update button immediately
                    btnRegister.setText("Registered");
                    btnRegister.setEnabled(false);

                } else {

                    Toast.makeText(
                            this,
                            "You may already be registered, or registration failed.",
                            Toast.LENGTH_SHORT
                    ).show();
                }

            });

            // Add event information and button to the screen
            layoutMemberEvents.addView(eventDetails);
            layoutMemberEvents.addView(btnRegister);
        }
    }
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {
        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == 100) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(
                        this,
                        "Notifications enabled!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        "Notifications permission denied.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        displayEvents();
    }
}
