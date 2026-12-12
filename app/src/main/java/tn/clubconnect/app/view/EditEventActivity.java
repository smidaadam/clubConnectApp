package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.model.Event;

public class EditEventActivity extends AppCompatActivity {

    private EditText etEditEventTitle;
    private EditText etEditEventDescription;
    private EditText etEditEventDate;
    private EditText etEditEventTime;
    private EditText etEditEventLocation;

    private Button btnUpdateEvent;

    private EventController eventController;
    private Event currentEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_event);

        // Connect XML views to Java
        etEditEventTitle = findViewById(R.id.etEditEventTitle);
        etEditEventDescription = findViewById(R.id.etEditEventDescription);
        etEditEventDate = findViewById(R.id.etEditEventDate);
        etEditEventTime = findViewById(R.id.etEditEventTime);
        etEditEventLocation = findViewById(R.id.etEditEventLocation);
        btnUpdateEvent = findViewById(R.id.btnUpdateEvent);

        // Initialize database architecture
        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        EventDAO eventDAO = new EventDAO(databaseHelper);
        eventController = new EventController(eventDAO);

        // Receive the selected event ID
        int eventId = getIntent().getIntExtra("EVENT_ID", -1);

        // Retrieve the event
        currentEvent = eventController.getEventById(eventId);

        if (currentEvent == null) {
            Toast.makeText(this, "Event not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Display existing event information
        etEditEventTitle.setText(currentEvent.getTitle());
        etEditEventDescription.setText(currentEvent.getDescription());
        etEditEventDate.setText(currentEvent.getDate());
        etEditEventTime.setText(currentEvent.getTime());
        etEditEventLocation.setText(currentEvent.getLocation());
        btnUpdateEvent.setOnClickListener(v -> {

            String title = etEditEventTitle.getText().toString().trim();
            String description = etEditEventDescription.getText().toString().trim();
            String date = etEditEventDate.getText().toString().trim();
            String time = etEditEventTime.getText().toString().trim();
            String location = etEditEventLocation.getText().toString().trim();

            Event updatedEvent = new Event(
                    currentEvent.getId(),
                    title,
                    description,
                    date,
                    time,
                    location,
                    currentEvent.getCreatedBy()
            );

            boolean success = eventController.updateEvent(updatedEvent);

            if (success) {
                Toast.makeText(
                        EditEventActivity.this,
                        "Event updated successfully!",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            } else {
                Toast.makeText(
                        EditEventActivity.this,
                        "Could not update event. Check the title.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}