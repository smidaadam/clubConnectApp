
package tn.clubconnect.app.view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import tn.clubconnect.app.R;
import android.widget.EditText;
import android.widget.Button;
import tn.clubconnect.app.security.SessionManager;
import tn.clubconnect.app.model.Event;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.dao.EventDAO;
import tn.clubconnect.app.controller.EventController;
import android.widget.Toast;
public class AddEventActivity extends AppCompatActivity {
    private EditText etEventTitle;
    private EditText etEventDescription;
    private EditText etEventDate;
    private EditText etEventTime;
    private EditText etEventLocation;
    private SessionManager sessionManager;
    private Button btnSaveEvent;

    private EventController eventController;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);
        etEventTitle = findViewById(R.id.etEventTitle);
        etEventDescription = findViewById(R.id.etEventDescription);
        etEventDate = findViewById(R.id.etEventDate);
        etEventTime = findViewById(R.id.etEventTime);
        etEventLocation = findViewById(R.id.etEventLocation);

        btnSaveEvent = findViewById(R.id.btnSaveEvent);
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

        EventDAO eventDAO = new EventDAO(databaseHelper);

        eventController = new EventController(eventDAO);
        sessionManager = new SessionManager(this);
        btnSaveEvent.setOnClickListener(v -> saveEvent());
    }
    private void saveEvent() {
        String title = etEventTitle.getText().toString().trim();

        String description = etEventDescription.getText().toString().trim();

        String date = etEventDate.getText().toString().trim();

        String time = etEventTime.getText().toString().trim();

        String location = etEventLocation.getText().toString().trim();
        int adminId = sessionManager.getUserId();
        Event event = new Event(
                0,
                title,
                description,
                date,
                time,
                location,
                adminId
        );
        boolean success = eventController.createEvent(event);
        if (success) {

            Toast.makeText(this,
                    "Event created successfully!",
                    Toast.LENGTH_SHORT).show();

            finish();

        } else {

            Toast.makeText(this,
                    "Could not create event. Check the information.",
                    Toast.LENGTH_LONG).show();
        }
    }
}
