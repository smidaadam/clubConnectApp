CLUBCONNECT - DEMO LOGIN ACCOUNTS

Administrator
Email: admin@clubconnect.tn
Password: Admin@123

Member
Email: member@clubconnect.tn
Password: Member@123

The app creates these accounts automatically on the login screen if they do not
already exist in the local SQLite database. Passwords are stored using the
existing PasswordUtils PBKDF2 hashing implementation.

IMPORTANT:
- These are classroom/demo credentials only.
- DemoAccountSeeder is called from LoginActivity and must be removed before
  publishing or deploying the app.
- Public registration remains restricted to MEMBER accounts.
- If an account already exists with one of these emails, the seeder does not
  overwrite its password or role. For a clean test, clear the app's data or
  uninstall/reinstall the app first (this also deletes local test records).
