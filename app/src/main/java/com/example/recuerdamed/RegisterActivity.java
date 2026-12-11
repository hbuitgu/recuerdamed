package com.example.recuerdamed;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.recuerdamed.data.AppDatabase;
import com.example.recuerdamed.data.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private Button btnRegister, btnBackToLogin, btnCaregiver, btnBack;
    private AppDatabase db;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = AppDatabase.getDatabase(this);

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnDoRegister);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);
        btnCaregiver = findViewById(R.id.btnCaregiverReg);
        btnBack = findViewById(R.id.btnBack);

        btnRegister.setOnClickListener(v -> saveUser());
        
        btnBackToLogin.setOnClickListener(v -> {
            finish(); // Regresa al Login
        });

        btnBack.setOnClickListener(v -> {
            finish(); // Regresa a la pantalla anterior
        });

        btnCaregiver.setOnClickListener(v -> {
            // Lógica para registro rápido de cuidador
            saveUserAsCaregiver();
        });
    }

    private void saveUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(name, email, password, "Paciente");

        executorService.execute(() -> {
            db.userDao().insert(user);
            runOnUiThread(() -> {
                Toast.makeText(this, "Cuenta creada con éxito", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finishAffinity(); // Cierra todo y abre Main
            });
        });
    }

    private void saveUserAsCaregiver() {
        // Implementación simplificada para demo
        User user = new User("Cuidador Demo", "cuidador@test.com", "123456", "Cuidador");
        executorService.execute(() -> {
            db.userDao().insert(user);
            runOnUiThread(() -> {
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finishAffinity();
            });
        });
    }
}
