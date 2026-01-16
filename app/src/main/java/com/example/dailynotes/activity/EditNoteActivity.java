package com.example.dailynotes.activity;

import android.os.Bundle;
import android.widget.EditText;

import com.example.dailynotes.R;
import com.example.dailynotes.database.DatabaseHelper;
import com.example.dailynotes.model.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class EditNoteActivity extends BaseActivity {

    EditText edTitle, edContent;
    FloatingActionButton btnSave;
    int noteId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        db = new DatabaseHelper(this);

        edTitle = findViewById(R.id.edTitle);
        edContent = findViewById(R.id.edContent);
        btnSave = findViewById(R.id.btnSave);

        // ambil data intent (AMAN)
        if (getIntent() != null && getIntent().hasExtra("id")) {
            noteId = getIntent().getIntExtra("id", -1);
            edTitle.setText(getIntent().getStringExtra("title"));
            edContent.setText(getIntent().getStringExtra("content"));
        } else {
            showToast("Data tidak ditemukan");
            finish();
        }

        btnSave.setOnClickListener(v -> {
            if (edTitle.getText().toString().isEmpty()
                    || edContent.getText().toString().isEmpty()) {
                showToast("Tidak boleh kosong");
                return;
            }

            Note note = new Note(
                    noteId,
                    edTitle.getText().toString(),
                    edContent.getText().toString()
            );

            db.updateNote(note);
            finish();
        });
    }
}
