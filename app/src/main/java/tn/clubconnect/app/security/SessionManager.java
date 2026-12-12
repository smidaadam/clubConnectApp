
package tn.clubconnect.app.security;

import android.content.Context;
import android.content.SharedPreferences;

import tn.clubconnect.app.model.User;

public class SessionManager {

    private static final String PREF_NAME = "ClubConnectSession";

    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_FULL_NAME = "full_name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_ROLE = "role";
    private static final String KEY_LOGGED_IN = "logged_in";

    private final SharedPreferences preferences;

    public SessionManager(Context context) {
        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    // SAVE LOGGED-IN USER
    public void saveSession(User user) {

        SharedPreferences.Editor editor = preferences.edit();

        editor.putInt(KEY_USER_ID, user.getId());
        editor.putString(KEY_FULL_NAME, user.getFullName());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_ROLE, user.getRole());
        editor.putBoolean(KEY_LOGGED_IN, true);

        editor.apply();
    }

    // CHECK LOGIN STATUS
    public boolean isLoggedIn() {
        return preferences.getBoolean(KEY_LOGGED_IN, false);
    }

    // GET CURRENT USER INFORMATION
    public int getUserId() {
        return preferences.getInt(KEY_USER_ID, -1);
    }

    public String getFullName() {
        return preferences.getString(KEY_FULL_NAME, "");
    }

    public String getEmail() {
        return preferences.getString(KEY_EMAIL, "");
    }

    public String getRole() {
        return preferences.getString(KEY_ROLE, "");
    }

    // UPDATE USER INFORMATION AFTER PROFILE EDITING
    public void updateUserInfo(String fullName, String email) {

        SharedPreferences.Editor editor = preferences.edit();

        editor.putString(KEY_FULL_NAME, fullName);
        editor.putString(KEY_EMAIL, email);

        editor.apply();
    }

    // LOGOUT
    public void logout() {
        preferences.edit().clear().apply();
    }
}
