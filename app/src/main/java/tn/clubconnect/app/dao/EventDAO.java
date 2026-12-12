
package tn.clubconnect.app.dao;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.model.Event;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    private DatabaseHelper databaseHelper;

    public boolean deleteEvent(int eventId) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        int rowsDeleted = db.delete(
                "events",
                "id = ?",
                new String[]{String.valueOf(eventId)}
        );

        return rowsDeleted > 0;
    }

    public boolean updateEvent(Event event) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("title", event.getTitle());
        values.put("description", event.getDescription());
        values.put("date", event.getDate());
        values.put("time", event.getTime());
        values.put("location", event.getLocation());
        values.put("created_by", event.getCreatedBy());

        int rowsAffected = db.update(
                "events",
                values,
                "id = ?",
                new String[]{String.valueOf(event.getId())}
        );

        return rowsAffected > 0;
    }

    public List<Event> getAllEvents() {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        List<Event> events = new ArrayList<>();

        Cursor cursor = db.query(
                "events",
                null,
                null,
                null,
                null,
                null,
                "date ASC, time ASC"
        );

        if (cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
                String time = cursor.getString(cursor.getColumnIndexOrThrow("time"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                int createdBy = cursor.getInt(cursor.getColumnIndexOrThrow("created_by"));

                Event event = new Event(
                        id,
                        title,
                        description,
                        date,
                        time,
                        location,
                        createdBy
                );

                events.add(event);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return events;
    }

    public EventDAO(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public boolean insertEvent(Event event) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("title", event.getTitle());
        values.put("description", event.getDescription());
        values.put("date", event.getDate());
        values.put("time", event.getTime());
        values.put("location", event.getLocation());
        values.put("created_by", event.getCreatedBy());

        long result = db.insert("events", null, values);

        return result != -1;
    }
    public Event getEventById(int eventId) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "events",
                null,
                "id = ?",
                new String[]{String.valueOf(eventId)},
                null,
                null,
                null
        );

        Event event = null;

        if (cursor.moveToFirst()) {

            event = new Event(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    cursor.getString(cursor.getColumnIndexOrThrow("date")),
                    cursor.getString(cursor.getColumnIndexOrThrow("time")),
                    cursor.getString(cursor.getColumnIndexOrThrow("location")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("created_by"))
            );

        }

        cursor.close();

        return event;
    }
}
