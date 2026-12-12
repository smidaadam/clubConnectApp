
package tn.clubconnect.app.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "clubconnect.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS TABLE
        db.execSQL(
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "full_name TEXT NOT NULL, " +
                        "email TEXT NOT NULL UNIQUE, " +
                        "password TEXT NOT NULL, " +
                        "role TEXT NOT NULL)"
        );

        // EVENTS TABLE
        db.execSQL(
                "CREATE TABLE events (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "title TEXT NOT NULL, " +
                        "description TEXT, " +
                        "date TEXT NOT NULL, " +
                        "time TEXT, " +
                        "location TEXT, " +
                        "created_by INTEGER, " +
                        "FOREIGN KEY(created_by) REFERENCES users(id))"
        );

        // REGISTRATIONS TABLE
        db.execSQL(
                "CREATE TABLE registrations (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "user_id INTEGER NOT NULL, " +
                        "event_id INTEGER NOT NULL, " +
                        "registration_date TEXT, " +
                        "status TEXT NOT NULL, " +
                        "UNIQUE(user_id, event_id), " +
                        "FOREIGN KEY(user_id) REFERENCES users(id), " +
                        "FOREIGN KEY(event_id) REFERENCES events(id))"
        );

        // ATTENDANCE TABLE
        db.execSQL(
                "CREATE TABLE attendance (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "user_id INTEGER NOT NULL, " +
                        "event_id INTEGER NOT NULL, " +
                        "attendance_date TEXT, " +
                        "present INTEGER NOT NULL DEFAULT 0, " +
                        "UNIQUE(user_id, event_id), " +
                        "FOREIGN KEY(user_id) REFERENCES users(id), " +
                        "FOREIGN KEY(event_id) REFERENCES events(id))"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {
        // Database migrations will be added when needed.
    }
}
