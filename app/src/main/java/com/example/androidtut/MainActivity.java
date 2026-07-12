package com.example.androidtut;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends BaseActivity {

    private static final String CHANNEL_ID = "myChannel";
    ListView courseList;
    Switch SwitchTheme;
    Button logout;
    Spinner courseDropDown;
    ArrayList<String> CourseArrayList = new ArrayList<>();
    private boolean isRecreating = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get theme preference for switch state
        SharedPreferences themePreferences = getSharedPreferences("theme", MODE_PRIVATE);
        SharedPreferences.Editor themeEditor = themePreferences.edit();
        boolean isDarkMode = themePreferences.getBoolean("darkMode", true);

        // Get login preference
        SharedPreferences sharedPreferences = getSharedPreferences("register", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Initialize views
        courseDropDown = findViewById(R.id.dropDown);
        courseList = findViewById(R.id.courseList);
        logout = findViewById(R.id.btnLogout);
        SwitchTheme = findViewById(R.id.switchTheme);

        // Set switch state according to saved theme
        SwitchTheme.setChecked(isDarkMode);

        // Theme toggle listener
        SwitchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isRecreating) {
                isRecreating = false;
                return;
            }
            themeEditor.putBoolean("darkMode", isChecked);
            themeEditor.apply();
            isRecreating = true;
            new android.os.Handler().postDelayed(this::recreate, 200);
        });

        // Logout button
        logout.setOnClickListener(v -> {
            editor.putBoolean("isLoggedIn", false);
            editor.apply();
            Toast.makeText(MainActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

            // Clear task and go to LoginActivity
            Intent login = new Intent(MainActivity.this, LoginActivity.class);
            login.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
        });

        // Course List Data
        CourseArrayList.add("Select a course item");
        CourseArrayList.add("Activity Life Cycle");
        CourseArrayList.add("Intent");
        CourseArrayList.add("Change Color");
        CourseArrayList.add("Send Notification");
        CourseArrayList.add("Fragments");
        CourseArrayList.add("Drawable layout");
        CourseArrayList.add("Drawer Layout with fragments");
        CourseArrayList.add("threads");
        CourseArrayList.add("Music Service");
        // ListView adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                CourseArrayList
        );
        courseList.setAdapter(adapter);

        // Spinner adapter
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                CourseArrayList
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        courseDropDown.setAdapter(spinnerAdapter);

        // Spinner item click
        courseDropDown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position == 0) return;
                switch (position) {
                    case 1:
                        startActivity(new Intent(MainActivity.this, ActivityLifeCycle.class));
                        break;
                    case 2:
                        Intent intent = new Intent(MainActivity.this, Intents.class);
                        intent.putExtra("TitleOfPage", CourseArrayList.get(position));
                        startActivity(intent);
                        break;
                    case 3:
                        startActivity(new Intent(MainActivity.this, changeColorActivity.class));
                        break;
                    case 4:
                        sendNotification();
                        break;
                    case 5:
                        startActivity(new Intent(MainActivity.this, fragments.class));

                        break;
                    case 6:
                        startActivity(new Intent(MainActivity.this,NavigationDrawerLayout.class));
                        break;
                    case 7:
                        startActivity(new Intent(MainActivity.this,FragmentDrawLay.class));
                        break;
                    case 8:
                        startActivity(new Intent(MainActivity.this,threads.class));
                        break;
                    case 9:
                        startActivity(new Intent(MainActivity.this,MusicServiceActivity.class));
                        break;
                }
                courseDropDown.setSelection(0);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // ListView item click
        courseList.setOnItemClickListener((parent, view, position, id) -> {
            if (position == 0) return;
            switch (position) {
                case 1:
                    startActivity(new Intent(MainActivity.this, ActivityLifeCycle.class));
                    break;
                case 2:
                    Intent intent = new Intent(MainActivity.this, Intents.class);
                    intent.putExtra("TitleOfPage", CourseArrayList.get(position));
                    startActivity(intent);
                    break;
                case 3:
                    startActivity(new Intent(MainActivity.this, changeColorActivity.class));
                    break;
                case 4:
                    sendNotification();
                    break;
                case 5:
                    startActivity(new Intent(MainActivity.this,fragments.class));
                    break;
                case 6:
                    startActivity(new Intent(MainActivity.this,NavigationDrawerLayout.class));
                    break;
                case 7:
                    startActivity(new Intent(MainActivity.this,FragmentDrawLay.class));
                    break;
                case 8:
                    startActivity(new Intent(MainActivity.this,threads.class));
                    break;
                case 9:
                    startActivity(new Intent(MainActivity.this,MusicServiceActivity.class));
                    break;

            }
        });
    }

    // Send Notification Method
    public void sendNotification() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "New Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            nm.createNotificationChannel(channel);
        }
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.notifyimage, null);
        Bitmap largeIcon = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
        Intent iNotify = new Intent(getApplicationContext(), MainActivity.class);
        iNotify.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            flags |= PendingIntent.FLAG_IMMUTABLE;
        }
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, iNotify, flags);
        Notification notification = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            notification = new Notification.Builder(this, CHANNEL_ID)
                    .setLargeIcon(largeIcon)
                    .setSmallIcon(R.drawable.notifyimage)
                    .setContentTitle("New Message")
                    .setContentText("New Message from Android List")
                    .setSubText("New Message")
                    .setContentIntent(pendingIntent)
                    .build();
        }
        nm.notify(100, notification);
    }
}
