package com.example.androidtut;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import android.os.Bundle;

public class changeColorActivity extends BaseActivity {
    private ConstraintLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_color);
        layout=findViewById(R.id.changeColor);
        layout.setBackgroundColor(ContextCompat.getColor(this,R.color.blue));
    }
}