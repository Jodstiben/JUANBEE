package com.example.myapplication;


import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SyllabusActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_syllabus);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        LinearLayout layoutSubjects = findViewById(R.id.layoutSubjects);

        addSubject(layoutSubjects, "Mathematics", "• Algebra\n• Geometry\n• Calculus");
        addSubject(layoutSubjects, "Science", "• Biology\n• Chemistry\n• Physics");
        addSubject(layoutSubjects, "English", "• Grammar\n• Literature\n• Composition");
    }

    private void addSubject(LinearLayout parentLayout, String subjectName, String topics) {
        LinearLayout subjectBlock = new LinearLayout(this);
        subjectBlock.setOrientation(LinearLayout.VERTICAL);
        subjectBlock.setBackgroundColor(0xFFFFFFFF);
        subjectBlock.setPadding(32, 32, 32, 32);
        subjectBlock.setElevation(6);

        TextView title = new TextView(this);
        title.setText(subjectName);
        title.setTextColor(0xFFF9B208);
        title.setTextSize(20);
        title.setPadding(0, 0, 0, 8);

        TextView content = new TextView(this);
        content.setText(topics);
        content.setTextSize(16);
        content.setTextColor(0xFF444444);

        subjectBlock.addView(title);
        subjectBlock.addView(content);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 24);
        subjectBlock.setLayoutParams(params);

        parentLayout.addView(subjectBlock);
    }
}
