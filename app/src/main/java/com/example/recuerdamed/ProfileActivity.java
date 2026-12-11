package com.example.recuerdamed;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.recuerdamed.data.AppDatabase;
import com.example.recuerdamed.data.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileActivity extends AppCompatActivity {

    private AppDatabase db;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        db = AppDatabase.getDatabase(this);

        findViewById(R.id.btnBackProfile).setOnClickListener(v -> finish());

        TextView tvName = findViewById(R.id.tvProfileName);
        TextView tvEmail = findViewById(R.id.tvProfileEmail);

        executorService.execute(() -> {
            User user = db.userDao().getUser();
            if (user != null) {
                runOnUiThread(() -> {
                    tvName.setText(user.name);
                    tvEmail.setText(user.email);
                });
            }
        });

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            // Lógica para cerrar sesión (en una app real borraríamos la sesión)
            Intent intent = new Intent(ProfileActivity.this, WelcomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
