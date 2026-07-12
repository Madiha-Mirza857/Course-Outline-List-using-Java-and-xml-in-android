package com.example.androidtut;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Intents extends BaseActivity {
  TextView tvTitle;
  Button shareQoutes,shareContact,sendMessage,webSearch,ViewMap,viewContacts,call;
  String title;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intents);
        tvTitle=findViewById(R.id.tvTitle);
        Intent intent=getIntent();
        title=intent.getStringExtra("TitleOfPage");
        tvTitle.setText(title+"  and types of Intent");
        shareQoutes=findViewById(R.id.qouteShareBtn);
        shareContact=findViewById(R.id.dialAction);
        sendMessage=findViewById(R.id.sendMessage);
        webSearch=findViewById(R.id.webSearch);
        ViewMap=findViewById(R.id.viewMap);
        viewContacts=findViewById(R.id.viewContacts);
        call=findViewById(R.id.call);
        shareQoutes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent=new Intent(Intent.ACTION_SEND);
                sendIntent.setType("text/plain");
                sendIntent.putExtra(Intent.EXTRA_TEXT,"Stay strong, stay positive, and never give up!");
                startActivity(sendIntent);
            }
        });
        shareContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent shareContact=new Intent(Intent.ACTION_DIAL, Uri.parse("tel:555-1234"));
                startActivity(shareContact);
            }

        });
        sendMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:555-4321"));
                intent.putExtra("sms_body",
                        "are we playing golf next Sunday?");
                startActivity(intent);
            }
        });
        webSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.youtube.com"));
                startActivity(intent);
            }
        });

        ViewMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=(" + "University of Gujrat" + ""));
                startActivity(intent);
            }
        });
        viewContacts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse("content://contacts/people/"));
                startActivity(intent);

            }
        });
        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent shareContact=new Intent(Intent.ACTION_CALL, Uri.parse("tel:555-1234"));
                startActivity(shareContact);

            }
        });






    }
}