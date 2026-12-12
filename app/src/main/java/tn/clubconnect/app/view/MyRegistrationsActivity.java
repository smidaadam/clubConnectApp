package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.dao.RegistrationDAO;
import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.controller.RegistrationController;
import tn.clubconnect.app.model.Event;
import tn.clubconnect.app.model.Registration;
import tn.clubconnect.app.security.SessionManager;

public class MyRegistrationsActivity extends AppCompatActivity {

    private LinearLayout layoutMyRegistrations;
    private TextView tvNoRegistrations;

    private RegistrationController registrationController;
    private EventController eventController;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_registrations);

        // Connect XML components
        layoutMyRegistrations = findViewById(R.id.layoutMyRegistrations);
        tvNoRegistrations = findViewById(R.id.tvNoRegistrations);

        // Initialize database
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

        RegistrationDAO registrationDAO = new RegistrationDAO(databaseHelper);
        registrationController = new RegistrationController(registrationDAO);

        EventDAO eventDAO = new EventDAO(databaseHelper);
        eventController = new EventController(eventDAO);

        // Get logged-in member
        sessionManager = new SessionManager(this);

        displayRegistrations();
    }

    private void displayRegistrations() {

        int userId = sessionManager.getUserId();

        List<Registration> registrations =
                registrationController.getRegistrationsByUser(userId);

        layoutMyRegistrations.removeAllViews();

        if (registrations.isEmpty()) {
            tvNoRegistrations.setVisibility(TextView.VISIBLE);
            return;
        }

        tvNoRegistrations.setVisibility(TextView.GONE);

        for (Registration registration : registrations) {

            Event event = eventController.getEventById(
                    registration.getEventId()
            );

            if (event == null) {
                continue;
            }

            TextView eventDetails = new TextView(this);

            String details =
                    event.getTitle() + "\n\n" +
                            "Description: " + event.getDescription() + "\n" +
                            "Date: " + event.getDate() + "\n" +
                            "Time: " + event.getTime() + "\n" +
                            "Location: " + event.getLocation() + "\n" +
                            "Registration Status: " + registration.getStatus();

            eventDetails.setText(details);
            eventDetails.setTextSize(16);
            eventDetails.setPadding(32, 32, 32, 32);
            eventDetails.setTextColor(0xFF202124);
            eventDetails.setBackgroundColor(0xFFFFFFFF);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 24);

            eventDetails.setLayoutParams(params);

            layoutMyRegistrations.addView(eventDetails);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (layoutMyRegistrations != null) {
            displayRegistrations();
        }
    }
}