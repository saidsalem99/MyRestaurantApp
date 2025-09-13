package com.example.myrestaurantapp;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class ProfileActivity extends AppCompatActivity {

    private EditText nameEdit, emailEdit;
    private Button updateBtn, logoutBtn;
    private AppDatabase db;
    private SessionManager session;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        nameEdit = findViewById(R.id.nameEdit);
        emailEdit = findViewById(R.id.emailEdit);
        updateBtn = findViewById(R.id.updateBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        session = new SessionManager(this);
        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "restaurant-db").allowMainThreadQueries().build();

        loadUser();

        updateBtn.setOnClickListener(v -> updateProfile());
        logoutBtn.setOnClickListener(v -> {
            session.logout();
            finish();
        });
    }

    private void loadUser() {
        int userId = session.getUserId();
        if (userId == -1) return;

        currentUser = db.userDao().loginById(userId);
        if (currentUser != null) {
            nameEdit.setText(currentUser.name);
            emailEdit.setText(currentUser.email);
        }
    }

    private void updateProfile() {
        if (currentUser == null) return;

        String newName = nameEdit.getText().toString().trim();
        String newEmail = emailEdit.getText().toString().trim();

        if (newName.isEmpty() || newEmail.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        currentUser.name = newName;
        currentUser.email = newEmail;

        db.userDao().update(currentUser);
        Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show();
    }
}
