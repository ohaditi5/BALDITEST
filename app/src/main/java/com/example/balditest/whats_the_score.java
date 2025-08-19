package com.example.balditest;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class whats_the_score extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_whats_the_score);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        notificationCompletedQuiz(this);
        init();
    }
    public void init()
    {
        System.out.println("yo im at score");
        int score = getIntent().getIntExtra("score",0);
        TextView textView = findViewById(R.id.textView);
        textView.setText("your grade is: " +Integer.toString(score*10));
        Intent intent = new Intent();
        intent.putExtra("score",(score*10));
        Button back = findViewById(R.id.button2);
        back.setOnClickListener((view) -> {
            setResult(RESULT_OK, intent);
            finish();
        });

    }

    public void notificationCompletedQuiz(Context context) {
        // Step 1: Create Notification Channel (For Android 8.0+)
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.O) return;
        String channelId = "quiz_channel";
        String channelName = "Daily Quiz Channel";
        int importance = NotificationManager.IMPORTANCE_HIGH;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(context.NOTIFICATION_SERVICE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "quiz_channel")
                .setSmallIcon(R.drawable.ic_launcher_foreground) // Replace with your own notification icon
                .setContentTitle("Baldi's Daily Quiz")
                .setContentText("Congratulations! You have completed a daily quiz.")
                .setPriority(NotificationCompat.PRIORITY_HIGH);
        NotificationChannel channel = new NotificationChannel(channelId, channelName, importance);
        notificationManager.createNotificationChannel(channel);
        notificationManager = getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(channel);

    }


}