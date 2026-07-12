package com.example.androidtut;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

public class threads extends AppCompatActivity {
    TextView tv;
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threads);

        // Get TextView reference
        tv = findViewById(R.id.steps);

        // Start a new thread for countdown
        new Thread(new Runnable() {
            @Override
            public void run() {
                // Countdown from 10 to 0
                for (int i = 10; i >= 0; i--) {
                    int count = i;

                    // Update UI on main thread
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            tv.setText("Countdown: " + count);
                        }
                    });

                    // Wait 1 second
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

                // Show toast when countdown finishes
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(threads.this, "Countdown Finishes", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }
}