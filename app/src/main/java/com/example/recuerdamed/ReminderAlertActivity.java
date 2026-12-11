package com.example.recuerdamed;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import java.io.File;

public class ReminderAlertActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder_alert);

        // Bloquear para que se vea sobre la pantalla de bloqueo si es necesario
        setShowWhenLocked(true);
        setTurnScreenOn(true);

        ImageView ivPhoto = findViewById(R.id.ivAlertMedPhoto);
        TextView tvName = findViewById(R.id.tvAlertMedName);
        TextView tvDose = findViewById(R.id.tvAlertMedDose);
        Button btnTaken = findViewById(R.id.btnTaken);

        String name = getIntent().getStringExtra("med_name");
        String dose = getIntent().getStringExtra("med_dose");
        String photoPath = getIntent().getStringExtra("med_photo");

        tvName.setText(name);
        tvDose.setText("Dosis: " + dose);

        if (photoPath != null && !photoPath.isEmpty()) {
            Glide.with(this).load(new File(photoPath)).into(ivPhoto);
        }

        btnTaken.setOnClickListener(v -> {
            // Aquí se podría marcar en la DB como "tomado"
            finish();
        });
    }
}
