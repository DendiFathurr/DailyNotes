package com.example.dailynotes.activity;

import androidx.appcompat.app.AppCompatActivity;
import com.example.dailynotes.database.DatabaseHelper;

public abstract class BaseActivity extends AppCompatActivity {
    protected DatabaseHelper db;

    protected void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}
