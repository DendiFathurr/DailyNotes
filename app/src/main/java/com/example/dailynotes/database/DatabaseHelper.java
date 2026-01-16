package com.example.dailynotes.database;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import com.example.dailynotes.model.Note;
import java.util.*;

public class DatabaseHelper extends SQLiteOpenHelper implements NoteRepository {

    private static final String DB_NAME = "notes.db";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE notes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "content TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS notes");
        onCreate(db);
    }

    @Override
    public void insert(Note note) {
        ContentValues cv = new ContentValues();
        cv.put("title", note.getTitle());
        cv.put("content", note.getContent());
        getWritableDatabase().insert("notes", null, cv);
    }

    @Override
    public List<Note> getAll() {
        List<Note> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM notes", null);
        while (c.moveToNext()) {
            list.add(new Note(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2)
            ));
        }
        return list;
    }

    @Override
    public void update(Note note) {
        ContentValues cv = new ContentValues();
        cv.put("title", note.getTitle());
        cv.put("content", note.getContent());
        getWritableDatabase().update("notes", cv, "id=?", new String[]{String.valueOf(note.getId())});
    }

    @Override
    public void delete(int id) {
        getWritableDatabase().delete("notes", "id=?", new String[]{String.valueOf(id)});
    }

    public int updateNote(Note note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", note.getTitle());
        values.put("content", note.getContent());

        return db.update(
                "notes",
                values,
                "id = ?",
                new String[]{String.valueOf(note.getId())}
        );
    }

    public void deleteNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("notes", "id = ?", new String[]{String.valueOf(id)});
    }


}
