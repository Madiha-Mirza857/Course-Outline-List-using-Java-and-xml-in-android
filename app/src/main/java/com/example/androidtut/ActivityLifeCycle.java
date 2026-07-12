package com.example.androidtut;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Toast;

public class ActivityLifeCycle extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_life_cycle);
        Toast.makeText(ActivityLifeCycle.this,"OnCreate",Toast.LENGTH_SHORT).show();

    }
    protected  void onStart(){
        super.onStart();
        Toast.makeText(ActivityLifeCycle.this,"OnStart",Toast.LENGTH_SHORT).show();

    }
    protected  void onResume(){
        super.onResume();
        Toast.makeText(ActivityLifeCycle.this,"OnResume",Toast.LENGTH_SHORT).show();

    }
    protected  void onPause(){
        super.onPause();
        Toast.makeText(ActivityLifeCycle.this,"OnPause",Toast.LENGTH_SHORT).show();

    }
    protected  void onRestart(){
        super.onRestart();
        Toast.makeText(ActivityLifeCycle.this,"OnRestart",Toast.LENGTH_SHORT).show();

    }
    protected  void onStop(){
        super.onStop();
        Toast.makeText(ActivityLifeCycle.this,"OnStop",Toast.LENGTH_SHORT).show();

    }
    protected  void onDestroy(){
        super.onDestroy();
        Toast.makeText(ActivityLifeCycle.this,"OnDestroy",Toast.LENGTH_SHORT).show();

    }















}