package com.example.lap_advcompro;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;

public class NoteMapper {
//    public static Note fromEntity(NoteEntity e) {
//            return null;
//    }
//
//    public class noteMapper {
//
//        static Gson gson = new Gson();
//
//        // OOP -> Entity
//        public static NoteEntity toEntity(Note note) {
//            if (note instanceof TextNote) {
//                return new NoteEntity(((TextNote) note).getTitle(), "text", null, ((TextNote) note).getTextContent(), note.createdDate);
//            } else if (note instanceof ChecklistNote) {
//                String jsonItems = gson.toJson(((ChecklistNote) note).getItems());
//                return new NoteEntity(((ChecklistNote) note).getTitle(), "checklist", jsonItems, null, ( note).createdDate);
//            }
//            return null;
//        }
//
//        // Entity -> OOP
//        public static Note fromEntity(NoteEntity entity) {
//            if (entity.getType().equals("text")) {
//                return new TextNote(entity.getTitle(), entity.getCreatedDate(), entity.getContent());
//            } else if (entity.getType().equals("checklist")) {
//                List<String> items = gson.fromJson(entity.getChecklistItemsJson(), new TypeToken<List<String>>(){}.getType());
//                return new ChecklistNote(entity.getTitle(), entity.getCreatedDate(), items);
//            }
//            return null;
//        }
//    }

}
