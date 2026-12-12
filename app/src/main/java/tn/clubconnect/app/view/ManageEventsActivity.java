
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import android.widget.Toast;
import tn.clubconnect.app.R;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.controller.EventController;
import tn.clubconnect.app.model.Event;
import android.content.Intent;
import android.widget.LinearLayout;
public class ManageEventsActivity extends AppCompatActivity {

    private Button btnAddEvent;
    private TextView tvManageEventsTitle;
    private TextView tvEmptyEvents;
    private EventController eventController;
    private LinearLayout layoutEvents;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_manage_events);

        btnAddEvent = findViewById(R.id.btnAddEvent);
        tvManageEventsTitle = findViewById(R.id.tvManageEventsTitle);
        tvEmptyEvents = findViewById(R.id.tvEmptyEvents);
        layoutEvents = findViewById(R.id.layoutEvents);
        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        EventDAO eventDAO = new EventDAO(databaseHelper);
        eventController = new EventController(eventDAO);

        displayEvents();
        btnAddEvent.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ManageEventsActivity.this,
                    AddEventActivity.class
            );

            startActivity(intent);

        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        displayEvents();
    }
    private void displayEvents() {

        // 1. Get all events from the database through the controller
        List<Event> events = eventController.getAllEvents();

        // 2. Clear the container before displaying events again
        layoutEvents.removeAllViews();

        // 3. Display a message if there are no events
        if (events.isEmpty()) {
            tvEmptyEvents.setText("No events created yet.");
            layoutEvents.addView(tvEmptyEvents);
            return;
        }

        // 4. Create one card for each event
        for (Event event : events) {

            LinearLayout eventCard = new LinearLayout(this);

            eventCard.setOrientation(LinearLayout.VERTICAL);
            eventCard.setPadding(32, 32, 32, 32);
            eventCard.setBackgroundColor(0xFFFFFFFF);
            // Create a TextView for event information
            TextView tvEventDetails = new TextView(this);

// Build the event information
            String details =
                    event.getTitle() + "\n\n" +
                            "Date: " + event.getDate() + "\n" +
                            "Time: " + event.getTime() + "\n" +
                            "Location: " + event.getLocation();

// Configure the TextView
            tvEventDetails.setText(details);
            tvEventDetails.setTextSize(16);
            tvEventDetails.setTextColor(0xFF202124);

// Add information inside the card
            eventCard.addView(tvEventDetails);
// Create a horizontal container for action buttons
            LinearLayout buttonLayout = new LinearLayout(this);

            buttonLayout.setOrientation(LinearLayout.HORIZONTAL);

// Create Edit button
            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setOnClickListener(v -> {

                Intent intent = new Intent(
                        ManageEventsActivity.this,
                        EditEventActivity.class
                );

                intent.putExtra("EVENT_ID", event.getId());

                startActivity(intent);

            });
// Create Delete button
            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setOnClickListener(v -> {

                boolean deleted = eventController.deleteEvent(event.getId());

                if (deleted) {
                    Toast.makeText(
                            ManageEventsActivity.this,
                            "Event deleted successfully!",
                            Toast.LENGTH_SHORT
                    ).show();

                    displayEvents();

                } else {
                    Toast.makeText(
                            ManageEventsActivity.this,
                            "Could not delete event.",
                            Toast.LENGTH_SHORT
                    ).show();
                }

            });
// Add buttons to the horizontal container
            buttonLayout.addView(btnEdit);
            buttonLayout.addView(btnDelete);

// Add the buttons container to the event card
            eventCard.addView(buttonLayout);
            // Card appearance
            eventCard.setPadding(32, 32, 32, 32);
            eventCard.setBackgroundColor(0xFFFFFFFF);

            // Space between cards
            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 24);

            eventCard.setLayoutParams(params);

            // Add this card to the screen
            layoutEvents.addView(eventCard);
        }
    }
}
