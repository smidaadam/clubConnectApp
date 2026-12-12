package tn.clubconnect.app.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.model.Registration;

public class RegistrationDAO {

    private DatabaseHelper databaseHelper;

    public RegistrationDAO(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }
    public boolean insertRegistration(Registration registration) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("user_id", registration.getUserId());
        values.put("event_id", registration.getEventId());
        values.put("registration_date", registration.getRegistrationDate());
        values.put("status", registration.getStatus());

        long result = db.insert("registrations", null, values);

        return result != -1;
    }

    public List<Registration> getRegistrationsByEvent(int eventId) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        List<Registration> registrations = new ArrayList<>();

        Cursor cursor = db.query(
                "registrations",
                null,
                "event_id = ?",
                new String[]{String.valueOf(eventId)},
                null,
                null,
                "registration_date DESC"
        );

        if (cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
                int registeredEventId = cursor.getInt(cursor.getColumnIndexOrThrow("event_id"));

                String registrationDate = cursor.getString(
                        cursor.getColumnIndexOrThrow("registration_date")
                );

                String status = cursor.getString(
                        cursor.getColumnIndexOrThrow("status")
                );

                Registration registration = new Registration(
                        id,
                        userId,
                        registeredEventId,
                        registrationDate,
                        status
                );

                registrations.add(registration);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return registrations;
    }
    public List<Registration> getRegistrationsByUser(int userId) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        List<Registration> registrations = new ArrayList<>();

        Cursor cursor = db.query(
                "registrations",
                null,
                "user_id = ?",
                new String[]{String.valueOf(userId)},
                null,
                null,
                "registration_date DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Registration registration = new Registration(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("user_id")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("event_id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("registration_date")),
                        cursor.getString(cursor.getColumnIndexOrThrow("status"))
                );

                registrations.add(registration);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return registrations;
    }
    public boolean isUserRegistered(int userId, int eventId) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "registrations",
                new String[]{"id"},
                "user_id = ? AND event_id = ?",
                new String[]{
                        String.valueOf(userId),
                        String.valueOf(eventId)
                },
                null,
                null,
                null
        );

        boolean registered = cursor.moveToFirst();

        cursor.close();

        return registered;
    }
    public List<String[]> getRegisteredMembersByEvent(int eventId) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        List<String[]> members = new ArrayList<>();

        String query =
                "SELECT users.full_name, users.email, " +
                        "registrations.registration_date, registrations.status, " +
                        "registrations.user_id " +
                        "FROM registrations " +
                        "INNER JOIN users ON registrations.user_id = users.id " +
                        "WHERE registrations.event_id = ? " +
                        "ORDER BY registrations.registration_date DESC";

        Cursor cursor = db.rawQuery(
                query,
                new String[]{String.valueOf(eventId)}
        );

        if (cursor.moveToFirst()) {

            do {
                String[] member = new String[]{
                        cursor.getString(0), // Full name
                        cursor.getString(1), // Email
                        cursor.getString(2), // Registration date
                        cursor.getString(3), // Status
                        cursor.getString(4)  // User ID
                };

                members.add(member);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return members;
    }
}