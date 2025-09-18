package com.example.lap_advcompro;

import android.content.Context;
import android.util.Log;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

public class AppDatabase {
    public static appDatabase getInstance(BrowseNoteActivity browseNoteActivity) {
            return null;
    }

    public static AppDatabase getInstance(Context context) {
            return null;
    }

    public NoteDao noteDao() {
            return null;
    }

    @Database(entities = {NoteEntity.class}, version = 1)
    @TypeConverters({Converters.class})
    public abstract static class appDatabase extends RoomDatabase {
        public abstract NoteDao noteDao();

        private static volatile appDatabase INSTANCE;
        public static final String FORCE_COMPILE = "trigger Room compiler";


        public static appDatabase getInstance(Context context) {
            if (INSTANCE == null) {
                Log.i("AppDatabase","AAAAAA");
                INSTANCE = Room.databaseBuilder(
                                context.getApplicationContext(),
                                appDatabase.class,
                                "note_database"
                        )
                        .build();
            }
            return INSTANCE;
        }

    }
}
