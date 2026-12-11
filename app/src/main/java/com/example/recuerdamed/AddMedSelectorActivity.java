package com.example.recuerdamed;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AddMedSelectorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_med_selector);

        findViewById(R.id.btnBackSelector).setOnClickListener(v -> finish());

        findViewById(R.id.btnTypePhoto).setOnClickListener(v -> openAddMedForm());
        findViewById(R.id.btnTypeRecipe).setOnClickListener(v -> openAddMedForm());
        findViewById(R.id.btnTypeManual).setOnClickListener(v -> openAddMedForm());
    }

    private void openAddMedForm() {
        startActivity(new Intent(this, AddMedicationActivity.class));
        finish();
    }
}
