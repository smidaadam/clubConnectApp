
package tn.clubconnect.app.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.model.Attendance;

public class AttendanceDAO {

    private final DatabaseHelper databaseHelper;

    public AttendanceDAO(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    // Save attendance or update it if it already exists
    public boolean saveAttendance(Attendance attendance) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("user_id", attendance.getUserId());
        values.put("event_id", attendance.getEventId());
        values.put("attendance_date", attendance.getAttendanceDate());
        values.put("present", attendance.isPresent() ? 1 : 0);

        int rowsUpdated = db.update(
                "attendance",
                values,
                "user_id = ? AND event_id = ?",
                new String[]{
                        String.valueOf(attendance.getUserId()),
                        String.valueOf(attendance.getEventId())
                }
        );

        if (rowsUpdated > 0) {
            return true;
        }

        long result = db.insert("attendance", null, values);

        return result != -1;
    }

    // Retrieve attendance records for a specific event
    public List<Attendance> getAttendanceByEvent(int eventId) {

        List<Attendance> attendanceList = new ArrayList<>();

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "attendance",
                null,
                "event_id = ?",
                new String[]{String.valueOf(eventId)},
                null,
                null,
                "attendance_date DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Attendance attendance = new Attendance(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("user_id")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("event_id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("attendance_date")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("present")) == 1
                );

                attendanceList.add(attendance);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return attendanceList;
    }
}
