package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.dao.RegistrationDAO;
import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.controller.RegistrationController;
import tn.clubconnect.app.model.Event;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;
public class AdminRegistrationsActivity extends AppCompatActivity {

    private Spinner spinnerEvents;
    private LinearLayout layoutRegisteredMembers;
    private TextView tvNoMembers;

    private EventController eventController;
    private RegistrationController registrationController;

    private List<Event> events;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_registrations);

        // Connect XML components
        spinnerEvents = findViewById(R.id.spinnerEvents);
        layoutRegisteredMembers = findViewById(R.id.layoutRegisteredMembers);
        tvNoMembers = findViewById(R.id.tvNoMembers);

        // Initialize database
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

        EventDAO eventDAO = new EventDAO(databaseHelper);
        eventController = new EventController(eventDAO);

        RegistrationDAO registrationDAO = new RegistrationDAO(databaseHelper);
        registrationController = new RegistrationController(registrationDAO);

        // Load events into the Spinner
        loadEvents();
    }

    private void loadEvents() {

        events = eventController.getAllEvents();

        List<String> eventTitles = new ArrayList<>();

        for (Event event : events) {
            eventTitles.add(event.getTitle());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                eventTitles
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerEvents.setAdapter(adapter);

        spinnerEvents.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id
                    ) {
                        Event selectedEvent = events.get(position);
                        displayRegisteredMembers(selectedEvent.getId());
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );
    }

    private void displayRegisteredMembers(int eventId) {

        List<String[]> members =
                registrationController.getRegisteredMembersByEvent(eventId);

        layoutRegisteredMembers.removeAllViews();

        if (members.isEmpty()) {
            tvNoMembers.setVisibility(TextView.VISIBLE);
            return;
        }

        tvNoMembers.setVisibility(TextView.GONE);

        for (String[] member : members) {

            TextView memberDetails = new TextView(this);

            String details =
                    "Name: " + member[0] + "\n" +
                            "Email: " + member[1] + "\n" +
                            "Registration date: " + member[2] + "\n" +
                            "Status: " + member[3];

            memberDetails.setText(details);
            memberDetails.setTextSize(16);
            memberDetails.setTextColor(0xFF202124);
            memberDetails.setPadding(32, 32, 32, 32);
            memberDetails.setBackgroundColor(0xFFFFFFFF);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 24);

            memberDetails.setLayoutParams(params);

            // Display member information
            layoutRegisteredMembers.addView(memberDetails);

// Create an email button dynamically
            Button btnSendEmail = new Button(this);
            btnSendEmail.setText("Send Email");

// Add button to the member's card
            LinearLayout.LayoutParams buttonParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            buttonParams.setMargins(0, 0, 0, 24);
            btnSendEmail.setLayoutParams(buttonParams);

            layoutRegisteredMembers.addView(btnSendEmail);

// Configure the implicit Intent
            btnSendEmail.setOnClickListener(v -> {

                String memberEmail = member[1];

                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:" + memberEmail));

                emailIntent.putExtra(
                        Intent.EXTRA_SUBJECT,
                        "ClubConnect - Event Information"
                );

                emailIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        "Hello " + member[0] + ",\n\n" +
                                "We are contacting you regarding your event registration.\n\n" +
                                "Best regards,\nClubConnect Admin"
                );

                try {
                    startActivity(Intent.createChooser(
                            emailIntent,
                            "Choose an email application"
                    ));
                } catch (Exception e) {
                    Toast.makeText(
                            this,
                            "No email application found.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }
    }
}