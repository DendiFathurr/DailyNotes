package com.example.dailynotes.activity;

import android.os.Bundle;
import android.widget.EditText;

import com.example.dailynotes.R;
import com.example.dailynotes.database.DatabaseHelper;
import com.example.dailynotes.model.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class AddNoteActivity extends BaseActivity {

    EditText edTitle, edContent;
    FloatingActionButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        db = new DatabaseHelper(this);

        edTitle = findViewById(R.id.edTitle);
        edContent = findViewById(R.id.edContent);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String title = edTitle.getText().toString().trim();
            String content = edContent.getText().toString().trim();

            if (title.isEmpty() || content.isEmpty()) {
                showToast("Catatan tidak boleh kosong");
                return;
            }

            db.insert(new Note(title, content));
            finish();
        });
    }
}
