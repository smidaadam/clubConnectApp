package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.dao.RegistrationDAO;
import tn.clubconnect.app.dao.AttendanceDAO;

import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.controller.RegistrationController;
import tn.clubconnect.app.controller.AttendanceController;

import android.widget.ArrayAdapter;

import java.util.ArrayList;
import java.util.List;

import tn.clubconnect.app.model.Event;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Toast;
public class AdminAttendanceActivity extends AppCompatActivity {

    private Spinner spinnerAttendanceEvents;
    private LinearLayout layoutAttendanceMembers;
    private TextView tvAttendanceEmpty;
    private EventController eventController;
    private RegistrationController registrationController;
    private AttendanceController attendanceController;
    private List<Event> eventList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_admin_attendance);

        // Connect Java variables to XML views
        spinnerAttendanceEvents =
                findViewById(R.id.spinnerAttendanceEvents);

        layoutAttendanceMembers =
                findViewById(R.id.layoutAttendanceMembers);

        tvAttendanceEmpty =
                findViewById(R.id.tvAttendanceEmpty);
        // Initialize database
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

// Initialize DAOs
        EventDAO eventDAO = new EventDAO(databaseHelper);
        RegistrationDAO registrationDAO = new RegistrationDAO(databaseHelper);
        AttendanceDAO attendanceDAO = new AttendanceDAO(databaseHelper);

// Initialize controllers
        eventController = new EventController(eventDAO);
        registrationController = new RegistrationController(registrationDAO);
        attendanceController = new AttendanceController(attendanceDAO);
        setupEventSelection();
        loadEvents();
    }
    private void loadEvents() {

        eventList = eventController.getAllEvents();

        List<String> eventTitles = new ArrayList<>();

        for (Event event : eventList) {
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

        spinnerAttendanceEvents.setAdapter(adapter);
    }
    private void setupEventSelection() {

        spinnerAttendanceEvents.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id
                    ) {

                        Event selectedEvent = eventList.get(position);

                        int eventId = selectedEvent.getId();

                        displayRegisteredMembers(eventId);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        layoutAttendanceMembers.removeAllViews();
                    }
                });
    }

    private void displayRegisteredMembers(int eventId) {

        // Clear the previous event's members
        layoutAttendanceMembers.removeAllViews();

        // Retrieve registered members
        List<String[]> members =
                registrationController.getRegisteredMembersByEvent(eventId);

        // Show an empty message if nobody registered
        if (members.isEmpty()) {
            tvAttendanceEmpty.setVisibility(View.VISIBLE);
            return;
        }

        tvAttendanceEmpty.setVisibility(View.GONE);

        for (String[] member : members) {

            int userId = Integer.parseInt(member[4]);

            // Create a container for this member
            LinearLayout memberCard = new LinearLayout(this);
            memberCard.setOrientation(LinearLayout.VERTICAL);
            memberCard.setPadding(20, 20, 20, 20);

            // Display member's name
            TextView tvName = new TextView(this);
            tvName.setText(member[0]);
            tvName.setTextSize(18);
            tvName.setTextColor(android.graphics.Color.BLACK);

            // Display member's email
            TextView tvEmail = new TextView(this);
            tvEmail.setText(member[1]);
            tvEmail.setTextSize(14);

            // Display registration status
            TextView tvStatus = new TextView(this);
            tvStatus.setText("Registration: " + member[3]);

            // Create attendance buttons
            Button btnPresent = new Button(this);
            btnPresent.setText("Present");

            Button btnAbsent = new Button(this);
            btnAbsent.setText("Absent");

            // Mark member as present
            btnPresent.setOnClickListener(v -> {

                boolean success = attendanceController.markAttendance(
                        userId,
                        eventId,
                        true
                );

                if (success) {
                    Toast.makeText(
                            this,
                            "Member marked as present",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });

            // Mark member as absent
            btnAbsent.setOnClickListener(v -> {

                boolean success = attendanceController.markAttendance(
                        userId,
                        eventId,
                        false
                );

                if (success) {
                    Toast.makeText(
                            this,
                            "Member marked as absent",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });

            // Add components to the member card
            memberCard.addView(tvName);
            memberCard.addView(tvEmail);
            memberCard.addView(tvStatus);
            memberCard.addView(btnPresent);
            memberCard.addView(btnAbsent);

            // Add the member card to the screen
            layoutAttendanceMembers.addView(memberCard);
        }
    }

}