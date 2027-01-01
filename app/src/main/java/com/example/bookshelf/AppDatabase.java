package com.example.bookshelf;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Book.class}, version = 1, exportSchema = true)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract BookDao bookDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "library.db")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries() // Allowed for this simple assignment, though not best practice for large apps
                    .build();
        }
        return instance;
    }
}
