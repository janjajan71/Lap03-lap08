package com.example.lap_advcompro;

import java.util.Date;

public class TextNote extends Note {
    public TextNote(String title, Date createdDate, String content) {

    }

    public TextNote() {

    }

    public void displayNote() {
        System.out.println("Title: " + getTitle());
        System.out.println("Content: " + getContent());
        System.out.println("Created Date: " + getcreatedDate());

    }
//attribute
    private String textContent;


    public String getTextContent() {
        return null;
    }
}