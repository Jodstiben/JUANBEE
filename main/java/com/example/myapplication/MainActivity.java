package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView; // Import the CardView class
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    // 1. Declare CardView variables
    private CardView cardCalendar;
    private CardView cardNotes;
    private CardView cardPomodoro;
    private CardView cardSyllabus;
    private CardView cardTodoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize variables using the new R.id values
        cardCalendar = findViewById(R.id.cardCalendar);
        cardNotes = findViewById(R.id.cardNotes);
        cardPomodoro = findViewById(R.id.cardPomodoro);
        cardSyllabus = findViewById(R.id.cardSyllabus);
        cardTodoList = findViewById(R.id.cardTodoList);

        // 3. Set OnClickListeners for the CardView objects

        cardCalendar.setOnClickListener(v -> {
            // NOTE: Ensure CalendarActivity.class exists
            startActivity(new Intent(MainActivity.this, CalendarActivity.class));
        });

        cardNotes.setOnClickListener(v -> {
            // NOTE: Ensure NotesActivity.class exists
            startActivity(new Intent(MainActivity.this, NotesActivity.class));
        });

        cardPomodoro.setOnClickListener(v -> {
            // NOTE: Ensure PomodoroActivity.class exists
            startActivity(new Intent(MainActivity.this, PomodoroActivity.class));
        });

        cardSyllabus.setOnClickListener(v -> {
            // NOTE: Ensure SyllabusActivity.class exists
            startActivity(new Intent(MainActivity.this, SyllabusActivity.class));
        });


    }
}