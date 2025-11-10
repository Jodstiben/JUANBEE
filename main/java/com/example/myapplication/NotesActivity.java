package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.content.Intent;
import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class NotesActivity extends AppCompatActivity {

    private RecyclerView recyclerViewNotes;
    private FloatingActionButton fabNewNote;
    private NoteAdapter noteAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        recyclerViewNotes = findViewById(R.id.recyclerViewNotes);
        fabNewNote = findViewById(R.id.fabNewNote);

        // 1. Set up the Layout Manager for the grid view (3 columns)
        int numberOfColumns = 3;
        GridLayoutManager layoutManager = new GridLayoutManager(this, numberOfColumns);
        recyclerViewNotes.setLayoutManager(layoutManager);

        // 2. Prepare mock data
        List<Note> notesList = createMockNotes();

        // 3. Create and set the Adapter
        noteAdapter = new NoteAdapter(notesList, this);
        recyclerViewNotes.setAdapter(noteAdapter);

        // 4. Set up the New Note button click (Launches the single Note Editor)
        fabNewNote.setOnClickListener(v -> {
            // NOTE: Replace 'NoteEditActivity.class' with your actual editor class
            startActivity(new Intent(NotesActivity.this, NoteEditActivity.class));
        });

        // Handle Back button to return to Main Menu
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private List<Note> createMockNotes() {
        // Create 8 sample notes to fill the grid for testing
        List<Note> notes = new ArrayList<>();
        notes.add(new Note("ROTC ANNOUNCEMENT", "Recognition Notes for the upcoming...", "10/31/25"));
        notes.add(new Note("Ang trick nada", "Halos 90 aall mag mangakop", "10/16/25"));
        notes.add(new Note("Agenda", "Project 315 presentation schedule...", "10/15/25"));
        notes.add(new Note("Maranga", "Morning routine checklist...", "10/14/25"));
        notes.add(new Note("HOUSE FRAME MAKING", "Steps for the DIY house frame...", "10/14/25"));
        notes.add(new Note("The atmosphere", "The atmosphere is composed of gases...", "9/21/25"));
        notes.add(new Note("Weekly", "Weekly study goals and review...", "9/21/25"));
        notes.add(new Note("Goodevening, @everyone!", "Final project team communication...", "9/12/25"));
        return notes;
    }
}