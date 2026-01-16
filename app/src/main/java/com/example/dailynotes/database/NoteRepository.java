package com.example.dailynotes.database;

import com.example.dailynotes.model.Note;
import java.util.List;

// Abstraction & DIP
public interface NoteRepository {
    void insert(Note note);
    List<Note> getAll();
    void update(Note note);
    void delete(int id);
}
