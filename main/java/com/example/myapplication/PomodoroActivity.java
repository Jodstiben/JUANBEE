package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class PomodoroActivity extends AppCompatActivity {

    private TextView textTimer;
    private Button btnStart, btnPause, btnReset, btnBreak, btnBack;

    private CountDownTimer countDownTimer;
    private boolean isTimerRunning = false;
    private boolean isBreakTime = false;

    private long startTimeInMillis = 25 * 60 * 1000; // 25 mins
    private long timeLeftInMillis = startTimeInMillis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro);

        textTimer = findViewById(R.id.textTimer);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnReset = findViewById(R.id.btnReset);
        btnBreak = findViewById(R.id.btnBreak);
        btnBack = findViewById(R.id.btnBack);

        updateTimerText();
        updateButtonStates(true, false, true);

        btnStart.setOnClickListener(v -> {
            if (!isTimerRunning) startTimer();
        });

        btnPause.setOnClickListener(v -> {
            if (isTimerRunning) pauseTimer();
        });

        btnReset.setOnClickListener(v -> resetTimer());

        btnBreak.setOnClickListener(v -> {
            if (!isTimerRunning && !isBreakTime) {
                startBreak();
            } else if (isTimerRunning) {
                Toast.makeText(this, "Finish current session first!", Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                updateButtonStates(true, false, true);

                if (isBreakTime) {
                    isBreakTime = false;
                    Toast.makeText(PomodoroActivity.this, "Break finished! Ready to work again.", Toast.LENGTH_LONG).show();
                    resetTimer();
                } else {
                    Toast.makeText(PomodoroActivity.this, "Pomodoro done! Time for a break!", Toast.LENGTH_LONG).show();
                    startBreak();
                }
            }
        }.start();

        isTimerRunning = true;
        updateButtonStates(false, true, false);
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isTimerRunning = false;
        updateButtonStates(true, false, true);
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        isTimerRunning = false;
        if (isBreakTime) {
            timeLeftInMillis = 5 * 60 * 1000; // if on break
        } else {
            timeLeftInMillis = 25 * 60 * 1000;
        }
        updateTimerText();
        updateButtonStates(true, false, true);
    }

    private void startBreak() {
        isBreakTime = true;
        startTimeInMillis = 5 * 60 * 1000; // 5 minutes
        timeLeftInMillis = startTimeInMillis;
        updateTimerText();
        startTimer();
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        textTimer.setText(String.format("%02d:%02d", minutes, seconds));
    }

    private void updateButtonStates(boolean startEnabled, boolean pauseEnabled, boolean breakEnabled) {
        btnStart.setEnabled(startEnabled);
        btnPause.setEnabled(pauseEnabled);
        btnBreak.setEnabled(breakEnabled);
    }
}
