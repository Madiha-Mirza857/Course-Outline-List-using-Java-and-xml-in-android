package com.example.androidtut;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences themePreferences = getSharedPreferences("theme", MODE_PRIVATE);
        boolean isDarkMode = themePreferences.getBoolean("darkMode", true);

        if (isDarkMode) {
            setTheme(R.style.Base_Theme_AndroidTut);
        } else {
            setTheme(R.style.LightTheme);
        }

        super.onCreate(savedInstanceState);
    }
}
