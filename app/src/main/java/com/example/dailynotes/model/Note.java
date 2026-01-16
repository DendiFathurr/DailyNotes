package com.example.dailynotes.model;

public class Note {
    private int id;
    private String title;
    private String content;

    // CREATE
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // UPDATE
    public Note(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    // GETTER
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }

    @Override
    public String toString() {
        return title;
    }
}
