package com.example.recuerdamed.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "medications")
public class Medication {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String name;
    public String dose;
    public String frequency;
    public String time;
    public String imagePath;
    public String observations;
    public int userId;

    public Medication(String name, String dose, String frequency, String time, String imagePath, String observations, int userId) {
        this.name = name;
        this.dose = dose;
        this.frequency = frequency;
        this.time = time;
        this.imagePath = imagePath;
        this.observations = observations;
        this.userId = userId;
    }
}
