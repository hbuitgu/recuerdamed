package com.example.recuerdamed;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        findViewById(R.id.btnBackHistory).setOnClickListener(v -> finish());

        LinearLayout container = findViewById(R.id.llHistoryRecords);
        
        // Simular registros para el diseño
        addRecord(container, "Losartán 50mg", "1 tableta", "08:00 AM", "08:15 AM");
        addRecord(container, "Metformina 850mg", "1 tableta", "02:00 PM", "02:05 PM");
    }

    private void addRecord(LinearLayout container, String name, String dose, String sched, String taken) {
        View view = LayoutInflater.from(this).inflate(R.layout.item_history_med, container, false);
        
        TextView tvName = view.findViewById(R.id.tvHistoryName);
        TextView tvDose = view.findViewById(R.id.tvHistoryDose);
        TextView tvSched = view.findViewById(R.id.tvHistorySchedTime);
        TextView tvTaken = view.findViewById(R.id.tvHistoryTakenTime);

        tvName.setText(name);
        tvDose.setText(dose);
        tvSched.setText(sched);
        tvTaken.setText(taken);

        container.addView(view);
    }
}
