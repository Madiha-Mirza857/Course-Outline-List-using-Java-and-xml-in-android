package com.example.androidtut;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MusicServiceActivity extends AppCompatActivity {
 BoundService boundService;
 MediaStateReceiver receiver;
 TextView tv;
 boolean isBound;


    Button btnStart ,btnStop,btnBoundStart,btnBoundStop,pauseBtn,pauseBoundBtn;
    ServiceConnection serviceConnection=new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            BoundService.LocalBinder binder=(BoundService.LocalBinder) service;
            boundService=binder.getServices();
            isBound=true;
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound=false;
        }
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_service);
        btnStop=findViewById(R.id.stopServiceBtn);
        btnStart=findViewById(R.id.startServiceBtn);
        btnBoundStart=findViewById(R.id.strtBoundBtn);
        btnBoundStop=findViewById(R.id.stpBoundBtn);
        pauseBtn=findViewById(R.id.pauseBtn);
        pauseBoundBtn=findViewById(R.id.pauseBoundBtn);
        tv=findViewById(R.id.statusTv);
        receiver=new MediaStateReceiver(tv);
         bindService(new Intent(MusicServiceActivity.this,BoundService.class) ,serviceConnection,BIND_AUTO_CREATE);
      
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             Intent intent=  new Intent(MusicServiceActivity.this,MusicService.class);
             intent.putExtra("ACTION","PLAY");
             startService(intent);
            }
        });
        pauseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=  new Intent(MusicServiceActivity.this,MusicService.class);
                intent.putExtra("ACTION","PAUSE");
                startService(intent);
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             Intent intent=new Intent(MusicServiceActivity.this,MusicService.class);
             intent.putExtra("ACTION","STOP");
                startService(intent);
            }
        });
        btnBoundStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isBound){
                    boundService.startMusic();
                }
            }
        });
        btnBoundStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isBound){
                    boundService.stopMusic();
                }
            }
        });
        pauseBoundBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isBound){
                    boundService.pauseMusic();
                }
            }
        });

    }

    @Override
    public void onResume(){
        super.onResume();
        registerReceiver(receiver,new IntentFilter(MediaConstants.Action_Media_State));


    }

    @Override
    public void onPause(){
        super.onPause();
        unregisterReceiver(receiver);
    }
}