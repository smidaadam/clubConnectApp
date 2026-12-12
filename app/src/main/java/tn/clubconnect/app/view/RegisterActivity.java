
package tn.clubconnect.app.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import tn.clubconnect.app.R;
import tn.clubconnect.app.controller.UserController;
import tn.clubconnect.app.dao.UserDAO;
import tn.clubconnect.app.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etRegisterEmail;
    private EditText etRegisterPassword;
    private EditText etConfirmPassword;

    private Button btnRegister;
    private TextView tvRegisterMessage;

    private UserController userController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Connect XML components
        etFullName = findViewById(R.id.etFullName);
        etRegisterEmail = findViewById(R.id.etRegisterEmail);
        etRegisterPassword = findViewById(R.id.etRegisterPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        tvRegisterMessage = findViewById(R.id.tvRegisterMessage);

        // Initialize database and controller
        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        UserDAO userDAO = new UserDAO(databaseHelper);
        userController = new UserController(userDAO);

        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {

        String fullName = etFullName.getText().toString().trim();
        String email = etRegisterEmail.getText().toString().trim();
        String password = etRegisterPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        if (fullName.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {

            tvRegisterMessage.setText("Please complete all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            tvRegisterMessage.setText("Passwords do not match.");
            return;
        }

        String result = userController.registerUser(
                fullName,
                email,
                password,
                "MEMBER"
        );

        tvRegisterMessage.setText(result);

        if ("Registration successful!".equals(result)) {
            Toast.makeText(this,
                    "Account created successfully!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
