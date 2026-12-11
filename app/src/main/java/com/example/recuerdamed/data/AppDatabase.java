package com.example.recuerdamed.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Database(entities = {User.class, Medication.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    
    public abstract UserDao userDao();
    public abstract MedicationDao medicationDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "recuerdamed_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    @Dao
    public interface UserDao {
        @Insert
        void insert(User user);

        @Query("SELECT * FROM users LIMIT 1")
        User getUser();
    }

    @Dao
    public interface MedicationDao {
        @Insert
        long insert(Medication medication);

        @androidx.room.Delete
        void delete(Medication medication);

        @Query("SELECT * FROM medications WHERE userId = :userId")
        List<Medication> getMedicationsForUser(int userId);
    }
}
