package com.example.lap_advcompro;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

import java.util.Date;

@Entity(tableName = "notes")
public class NoteEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    private String title;

    @NonNull
    private String type; // "text" หรือ "checklist"

    private String checklistItemsJson; // null ถ้าเป็น textnote
    private String content; // null ถ้าเป็น checklist

    @ColumnInfo(name = "createdDate")
    private Date createdDate;

    public NoteEntity(@NonNull String title, @NonNull String type,
                      String checklistItemsJson, String content, Date createdDate) {
        this.title = title;
        this.type = type;
        this.checklistItemsJson = checklistItemsJson;
        this.content = content;
        this.createdDate = createdDate;
    }

    public NoteEntity(String title, String checklist, String jsonItems, String content, String createdDate) {

    }

    // Getter และ Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    @NonNull
    public String getType() {
        return type;
    }

    public void setType(@NonNull String type) {
        this.type = type;
    }

    public String getChecklistItemsJson() {
        return checklistItemsJson;
    }

    public void setChecklistItemsJson(String checklistItemsJson) {
        this.checklistItemsJson = checklistItemsJson;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
}
