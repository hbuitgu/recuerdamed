package com.example.recuerdamed;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.recuerdamed.data.AppDatabase;
import com.example.recuerdamed.data.Medication;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private TextView tvEmptyMessage;
    private FloatingActionButton fabAdd;
    private RecyclerView rvMedications;
    private MedicationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        db = AppDatabase.getDatabase(this);

        executorService.execute(() -> {
            if (db.userDao().getUser() == null) {
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
                finish();
            } else {
                runOnUiThread(() -> {
                    setContentView(R.layout.activity_main);
                    setupMainUI();
                });
            }
        });
    }

    private void setupMainUI() {
        tvEmptyMessage = findViewById(R.id.tvEmptyMessage);
        fabAdd = findViewById(R.id.fabAddMedication);
        rvMedications = findViewById(R.id.rvMedications);
        
        TextView tvWelcome = findViewById(R.id.tvWelcomeUser);
        TextView tvDate = findViewById(R.id.tvCurrentDate);
        LinearLayout btnHistory = findViewById(R.id.btnHistoryNav);
        LinearLayout btnProfile = findViewById(R.id.btnProfileNav);

        adapter = new MedicationAdapter();
        rvMedications.setLayoutManager(new LinearLayoutManager(this));
        rvMedications.setAdapter(adapter);

        // Mostrar fecha actual
        String date = new java.text.SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy", new java.util.Locale("es", "ES")).format(new java.util.Date());
        tvDate.setText(date.substring(0, 1).toUpperCase() + date.substring(1));

        btnHistory.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HistoryActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        });

        executorService.execute(() -> {
            com.example.recuerdamed.data.User user = db.userDao().getUser();
            if (user != null) {
                runOnUiThread(() -> tvWelcome.setText("Hola, " + user.name));
            }
        });

        adapter.setOnDeleteClickListener(med -> {
            executorService.execute(() -> {
                // Aquí deberías también cancelar la alarma si fuera un sistema real completo
                db.medicationDao().delete(med);
                checkMedications();
            });
        });

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddMedSelectorActivity.class));
        });

        checkMedications();
    }

    private void checkMedications() {
        executorService.execute(() -> {
            int userId = db.userDao().getUser().id;
            List<Medication> meds = db.medicationDao().getMedicationsForUser(userId);
            runOnUiThread(() -> {
                boolean hasMeds = !meds.isEmpty();
                tvEmptyMessage.setVisibility(hasMeds ? android.view.View.GONE : android.view.View.VISIBLE);
                adapter.setMedications(meds);
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (fabAdd != null) {
            checkMedications();
        }
    }
}
