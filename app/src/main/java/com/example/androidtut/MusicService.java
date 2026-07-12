package com.example.androidtut;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.provider.Settings;

public class MusicService extends Service {
    MediaPlayer mp;
    public MusicService() {
    }



    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
       if(mp==null){
           mp = MediaPlayer.create(this, Settings.System.DEFAULT_ALARM_ALERT_URI);
           mp.setLooping(true);
       }
        String action=intent.getStringExtra("ACTION");
       if("PLAY".equals(action)){
           mp.start();
           sendState(MediaConstants.State_Music_Playing);

       } else if("PAUSE".equals(action)){
        if(mp.isPlaying()){
            mp.pause();
            sendState(MediaConstants.State_Music_Pause);
        }


       }
       else if("STOP".equals(action)){
           if(mp.isPlaying()){
               mp.stop();
               mp.release();
               mp=null;
               sendState(MediaConstants.State_Music_Stopped);
               stopSelf();
           }
       }


        return START_STICKY;
    }

//    @Override
//    public void onDestroy() {
//        if(mp.isPlaying())
//        {
//            mp.stop();
//            mp.release();
//        }
//        super.onDestroy();
//    }

private  void sendState(String state){
        Intent intent =new Intent(MediaConstants.Action_Media_State);
        intent.putExtra("STATE",state);
        sendBroadcast(intent);

}

    @Override
    public IBinder onBind(Intent intent) {
         return null;
    }

}