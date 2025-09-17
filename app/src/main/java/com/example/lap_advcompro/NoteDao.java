package com.example.lap_advcompro;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;

import java.util.List;

import retrofit2.http.Query;

@Dao
public interface NoteDao {

    @Insert
    void insert(NoteEntity note);

//    @Query("SELECT * FROM notes ORDER BY createdDate DESC")
    List<NoteEntity> getAll();

    @Delete
    void delete(NoteEntity note);
}