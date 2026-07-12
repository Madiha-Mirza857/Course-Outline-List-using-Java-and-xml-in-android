package com.example.androidtut;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.LinearLayout;

import com.google.android.material.navigation.NavigationView;

public class FragmentDrawLay extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    LinearLayout linearLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fragment_draw_lay);


        navigationView =findViewById(R.id.navigationView);
        drawerLayout=findViewById(R.id.drawerLayoutt);
        navigationView.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                        Fragment fragment=null;
                        if(item.getItemId()==R.id.firstFragment){
                            fragment=new firstFragment();

                        }
                        else if(item.getItemId()==R.id.secondFragment){
                            fragment=new SecondFragment();

                        }
                        else if(item.getItemId()==R.id.fragment_maps){
                            fragment=new MapsFragment();

                        }

                        loadFragments(fragment);
                       drawerLayout.closeDrawers();


                        return true;
                    }
                }
        );
    }
 public void   loadFragments(Fragment fragment){
        getSupportFragmentManager().beginTransaction().replace(R.id.linearFragmentLayout,fragment).commit();

    }
}