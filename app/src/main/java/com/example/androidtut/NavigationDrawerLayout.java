

package com.example.androidtut;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import com.google.android.material.navigation.NavigationView;
import android.view.MenuItem;
import android.content.Intent;

public class NavigationDrawerLayout extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_navigation_drawer_layout);
        navigationView = (NavigationView) findViewById(R.id.navView);
        navigationView.setNavigationItemSelectedListener(this);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        // Handle navigation item clicks here
        if(item.getItemId()==R.id.navChangeColor){
            Intent intent = new Intent(NavigationDrawerLayout.this, changeColorActivity.class);
            startActivity(intent);
        } else if(item.getItemId()==R.id.navFragments){
            Intent intent = new Intent(NavigationDrawerLayout.this, fragments.class);
            startActivity(intent);
        } else if(item.getItemId()==R.id.navMenu){
            Intent intent = new Intent(NavigationDrawerLayout.this, MainActivity.class);
            startActivity(intent);
        } else if (item.getItemId()==R.id.navIntent) {
            Intent intent = new Intent(NavigationDrawerLayout.this, Intents.class);
            startActivity(intent);
        }
        else if (item.getItemId()==R.id.navMapActivity) {
            Intent intent = new Intent(NavigationDrawerLayout.this, MapsActivity.class);
            startActivity(intent);
        }
        return true;
    }
}

