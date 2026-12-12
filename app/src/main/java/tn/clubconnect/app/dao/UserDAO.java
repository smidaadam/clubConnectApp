
package tn.clubconnect.app.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private final DatabaseHelper databaseHelper;

    public UserDAO(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    // INSERT USER
    public boolean insertUser(User user) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("full_name", user.getFullName());
        values.put("email", user.getEmail());
        values.put("password", user.getPassword());
        values.put("role", user.getRole());

        return db.insert("users", null, values) != -1;


    }

    // FIND USER BY EMAIL
    public User getUserByEmail(String email) {

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "users",
                null,
                "email = ?",
                new String[]{email},
                null,
                null,
                null
        );

        User user = null;

        if (cursor.moveToFirst()) {

            user = new User(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("full_name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    cursor.getString(cursor.getColumnIndexOrThrow("password")),
                    cursor.getString(cursor.getColumnIndexOrThrow("role"))
            );
        }

        cursor.close();

        return user;
    }

    // GET ALL USERS
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        SQLiteDatabase db = databaseHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM users", null);

        while (cursor.moveToNext()) {

            User user = new User(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
            );

            users.add(user);
        }

        cursor.close();

        return users;
    }


    // UPDATE USER PROFILE

    public boolean updateUserProfile(int userId, String fullName, String email) {

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        // Check whether the user exists
        Cursor cursor = db.query(
                "users",
                new String[]{"id"},
                "id = ?",
                new String[]{String.valueOf(userId)},
                null,
                null,
                null
        );

        boolean userExists = cursor.moveToFirst();
        cursor.close();

        if (!userExists) {
            return false;
        }

        ContentValues values = new ContentValues();
        values.put("full_name", fullName);
        values.put("email", email);

        db.update(
                "users",
                values,
                "id = ?",
                new String[]{String.valueOf(userId)}
        );

        return true;
    }



}
