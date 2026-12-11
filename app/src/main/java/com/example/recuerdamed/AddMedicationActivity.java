package com.example.recuerdamed;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.bumptech.glide.Glide;
import com.example.recuerdamed.data.AppDatabase;
import com.example.recuerdamed.data.Medication;
import com.example.recuerdamed.receiver.AlarmReceiver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddMedicationActivity extends AppCompatActivity {

    private EditText etMedName, etDose;
    private Button btnSetTime, btnSave, btnTakePhoto;
    private ImageView ivMedPhoto;
    private String selectedTime = "";
    private String currentPhotoPath = "";
    private AppDatabase db;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    private final ActivityResultLauncher<Uri> takePictureLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicture(),
            result -> {
                if (result) {
                    Glide.with(this).load(currentPhotoPath).into(ivMedPhoto);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medication);

        db = AppDatabase.getDatabase(this);

        etMedName = findViewById(R.id.etMedName);
        etDose = findViewById(R.id.etDose);
        btnSetTime = findViewById(R.id.btnSetTime);
        btnSave = findViewById(R.id.btnSaveMedication);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);
        ivMedPhoto = findViewById(R.id.ivMedicationPhoto);

        btnSetTime.setOnClickListener(v -> showTimePicker());
        btnTakePhoto.setOnClickListener(v -> dispatchTakePictureIntent());
        btnSave.setOnClickListener(v -> saveMedication());
    }

    private void showTimePicker() {
        Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minuteOfHour) -> {
                    selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
                    btnSetTime.setText("HORA: " + selectedTime);
                }, hour, minute, true);
        timePickerDialog.show();
    }

    private void dispatchTakePictureIntent() {
        File photoFile = null;
        try {
            photoFile = createImageFile();
        } catch (IOException ex) {
            Toast.makeText(this, "Error al crear archivo de imagen", Toast.LENGTH_SHORT).show();
        }
        if (photoFile != null) {
            Uri photoURI = FileProvider.getUriForFile(this,
                    "com.example.recuerdamed.fileprovider",
                    photoFile);
            takePictureLauncher.launch(photoURI);
        }
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName, ".jpg", storageDir);
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void saveMedication() {
        String name = etMedName.getText().toString().trim();
        String dose = etDose.getText().toString().trim();

        if (name.isEmpty() || selectedTime.isEmpty()) {
            Toast.makeText(this, "Nombre y Hora son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        executorService.execute(() -> {
            int userId = db.userDao().getUser().id;
            Medication med = new Medication(name, dose, "Diaria", selectedTime, currentPhotoPath, "", userId);
            long id = db.medicationDao().insert(med);
            med.id = (int) id;
            
            // Programar la alarma
            scheduleAlarm(med);

            runOnUiThread(() -> {
                Toast.makeText(this, "Remedio guardado y alarma programada", Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }

    private void scheduleAlarm(Medication med) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        
        // Verificar permiso para alarmas exactas en Android 12+
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            if (alarmManager != null && !alarmManager.canScheduleExactAlarms()) {
                Intent intent = new Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                startActivity(intent);
                return;
            }
        }

        Intent intent = new Intent(this, AlarmReceiver.class);
        intent.putExtra("med_name", med.name);
        intent.putExtra("med_dose", med.dose);
        intent.putExtra("med_photo", med.imagePath);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, med.id, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String[] timeParts = med.time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        // Si la hora ya pasó hoy, programar para mañana
        if (calendar.before(Calendar.getInstance())) {
            calendar.add(Calendar.DATE, 1);
        }

        if (alarmManager != null) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
        }
    }
}
