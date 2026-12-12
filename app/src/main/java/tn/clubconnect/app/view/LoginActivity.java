
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import tn.clubconnect.app.security.SessionManager;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import tn.clubconnect.app.R;
import tn.clubconnect.app.dao.UserDAO;
import tn.clubconnect.app.database.DatabaseHelper;
import tn.clubconnect.app.controller.UserController;
import tn.clubconnect.app.model.User;
import tn.clubconnect.app.utils.DemoAccountSeeder;
public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvLoginMessage;
    private SessionManager sessionManager;
    private UserController userController;
    private Button btnGoToRegister;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Connect XML components to Java
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvLoginMessage = findViewById(R.id.tvLoginMessage);
        btnGoToRegister = findViewById(R.id.btnGoToRegister);

        btnGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
        // Initialize database and controller
        DatabaseHelper helper = new DatabaseHelper(this);
        UserDAO userDAO = new UserDAO(helper);
        userController = new UserController(userDAO);

        // Demo-only accounts are created once, when they do not already exist.
        DemoAccountSeeder.seedIfMissing(userDAO, userController);

        sessionManager = new SessionManager(this);
        // Login button listener
        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            tvLoginMessage.setText("Please enter your email and password.");
            return;
        }

        User user = userController.loginUser(email, password);

        if (user == null) {
            tvLoginMessage.setText("Invalid email or password.");
            return;
        }

        tvLoginMessage.setText("");
        sessionManager.saveSession(user);

        Intent intent;
        if ("ADMIN".equals(user.getRole())) {
            intent = new Intent(LoginActivity.this, AdminDashboardActivity.class);
        } else if ("MEMBER".equals(user.getRole())) {
            intent = new Intent(LoginActivity.this, MemberDashboardActivity.class);
        } else {
            sessionManager.logout();
            tvLoginMessage.setText("Invalid user role.");
            return;
        }

        startActivity(intent);
        finish();
    }
}
