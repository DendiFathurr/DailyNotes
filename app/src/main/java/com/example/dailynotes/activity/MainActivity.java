package com.example.dailynotes.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;

import com.example.dailynotes.R;
import com.example.dailynotes.adapter.NoteAdapter;
import com.example.dailynotes.database.DatabaseHelper;
import com.example.dailynotes.model.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends BaseActivity {

    ListView listNotes;
    List<Note> noteList;
    LinearLayout emptyView;
    NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        listNotes = findViewById(R.id.listNotes);
        emptyView = findViewById(R.id.emptyView);
        FloatingActionButton btnAdd = findViewById(R.id.btnAdd);

        //  Tambah catatan
        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class))
        );

        //  Klik → Edit
        listNotes.setOnItemClickListener((parent, view, position, id) -> {
            Note note = noteList.get(position);

            Intent intent = new Intent(this, EditNoteActivity.class);
            intent.putExtra("id", note.getId());
            intent.putExtra("title", note.getTitle());
            intent.putExtra("content", note.getContent());
            startActivity(intent);
        });

        //  Long click → Edit / Hapus
        listNotes.setOnItemLongClickListener((parent, view, position, id) -> {
            Note note = noteList.get(position);

            String[] options = {"Edit", "Hapus"};

            new AlertDialog.Builder(this)
                    .setTitle("Pilih Aksi")
                    .setItems(options, (dialog, which) -> {

                        if (which == 0) {
                            // Edit
                            Intent intent = new Intent(this, EditNoteActivity.class);
                            intent.putExtra("id", note.getId());
                            intent.putExtra("title", note.getTitle());
                            intent.putExtra("content", note.getContent());
                            startActivity(intent);
                        } else {
                            // Hapus
                            new AlertDialog.Builder(this)
                                    .setTitle("Hapus Catatan")
                                    .setMessage("Yakin ingin menghapus catatan ini?")
                                    .setPositiveButton("Hapus", (d, w) -> {
                                        db.deleteNote(note.getId());
                                        loadNotes();
                                    })
                                    .setNegativeButton("Batal", null)
                                    .show();
                        }

                    })
                    .show();

            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        noteList = db.getAll();

        if (noteList.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            listNotes.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            listNotes.setVisibility(View.VISIBLE);

            adapter = new NoteAdapter(this, noteList);
            listNotes.setAdapter(adapter);
        }
    }
}
