package com.example.androidtut;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.provider.MediaStore;
import android.provider.Settings;

public class BoundService extends Service {
    private  final IBinder iBinder=new LocalBinder();
    MediaPlayer mp;
    public BoundService() {
    }

    @Override
     public void onCreate(){
        super.onCreate();
        mp=MediaPlayer.create(this, Settings.System.DEFAULT_RINGTONE_URI);
        mp.setLooping(true);

     }
     public void startMusic(){
        if(!mp.isPlaying()){

            mp.start();
            stateChange(MediaConstants.State_Music_Playing);



        }
     }
    public  void stopMusic(){
        if(mp.isPlaying()){
            mp.stop();

            mp.prepareAsync();
            stateChange(MediaConstants.State_Music_Stopped);
        }
    }

    public void pauseMusic(){
        if(mp.isPlaying()){
            mp.pause();
            stateChange(MediaConstants.State_Music_Pause);


        }
    }
    @Override
    public  void onDestroy(){
        super.onDestroy();
        if(mp!=null){
            mp.stop();
            mp.release();
        }
    }


    public void stateChange(String state){
        Intent intent=new Intent(MediaConstants.Action_Media_State);
        intent.putExtra("STATE",MediaConstants.State_Music_Stopped);
        sendBroadcast(intent);

    }
     public class LocalBinder extends Binder{

        BoundService getServices(){
            return BoundService.this;
         }
     }
    @Override
    public IBinder onBind(Intent intent) {

      return iBinder;  }
}