package com.example.androidtut;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MediaStateReceiver extends BroadcastReceiver {

    TextView statusText;

    public  MediaStateReceiver(TextView tv){
        statusText=tv;

    }
    @Override
    public void onReceive(Context context, Intent intent) {
        String state=intent.getStringExtra("STATE");
        statusText.setText("Media Status: "+state);
    }
}