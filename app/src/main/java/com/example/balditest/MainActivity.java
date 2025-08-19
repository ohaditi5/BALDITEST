package com.example.balditest;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private Button btn;
    private Intent intent;
    private boolean isBaby = false;
    private TextView bestScore;
    private int REQUEST_CODE;
    private int prevScore = 0;
    private Button resetPB;
    private LinearLayout dialogLayout;
    private AlertDialog.Builder resetScore;
    private Button dialogYes, dialogNo;
    private static final String CHANNEL_ID = "daily_notifi";
    private static final String CHANNEL_NAME = "Daily Notification";
    private static final int NOTIFICATION_ID = 1030;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
    }
    public void init()
    {
        System.out.println("yo im at start");
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view)
            {
                intent = new Intent(MainActivity.this, baldis_QUIZ.class);
                intent.putExtra("isBaby",isBaby);
                startActivityForResult(intent, REQUEST_CODE);
                System.out.println("umm im back at main");

            }
        });
        Switch mySwitch = findViewById(R.id.Switch);
        mySwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
            {
                mySwitch.setText("Baby mode: ON");
                isBaby = true;
            }
            else
            {
                mySwitch.setText("Baby mode: OFF");
                isBaby = false;
            }
        });
    }
    protected void onActivityResult(int source, int result, Intent data) {
        super.onActivityResult(source, result, data);
        if (result == this.RESULT_OK) {
            int score = data.getIntExtra("score", 0);
            if (score > prevScore) {
                prevScore = score;
            }
            bestScore = findViewById(R.id.textView2);
            bestScore.setText("Best score: " + Integer.toString(prevScore));
            resetPB = findViewById(R.id.resetPB);
            resetPB.setVisibility(View.VISIBLE);

            resetPB.setOnClickListener(view -> {
                AlertDialog.Builder resetScore = new AlertDialog.Builder(this);
                resetScore.setTitle("Delete Best Score");
                resetScore.setMessage("Are you sure you want to delete your best score?");
                resetScore.setView(getLayoutInflater().inflate(R.layout.reset_score_alert_dialog, null));

                resetScore.setPositiveButton("Yes", (dialog, which) -> {
                    resetPB.setVisibility(View.GONE);
                    bestScore.setText("");
                });

                resetScore.setNegativeButton("No", (dialog, which) -> {
                    // Do nothing or dismiss the dialog
                });

                resetScore.show();
            });
        }
    }



}