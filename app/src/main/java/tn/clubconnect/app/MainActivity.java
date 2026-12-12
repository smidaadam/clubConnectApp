
package tn.clubconnect.app;

import android.os.Bundle;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.view.AdminDashboardActivity;
import tn.clubconnect.app.view.LoginActivity;
import tn.clubconnect.app.view.MemberDashboardActivity;
import tn.clubconnect.app.security.SessionManager;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Access the saved user session
        SessionManager sessionManager = new SessionManager(this);

        // Decide which screen to open
        Intent intent;

        if (sessionManager.isLoggedIn()) {

            String role = sessionManager.getRole();

            if ("MEMBER".equals(role)) {

                intent = new Intent(
                        MainActivity.this,
                        MemberDashboardActivity.class
                );

            } else if ("ADMIN".equals(role)) {

                intent = new Intent(
                        MainActivity.this,
                        AdminDashboardActivity.class
                );

            } else {

                sessionManager.logout();

                intent = new Intent(
                        MainActivity.this,
                        LoginActivity.class
                );
            }

        } else {

            // No active session: open the login screen
            intent = new Intent(
                    MainActivity.this,
                    LoginActivity.class
            );
        }

        // Open the selected screen
        startActivity(intent);

        // Close MainActivity
        finish();
    }
}
