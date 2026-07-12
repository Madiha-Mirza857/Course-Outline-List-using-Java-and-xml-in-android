package com.example.androidtut;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends BaseActivity {

    Button login;
    TextView register;
    EditText editUser, editPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        login = findViewById(R.id.btnLogin);
        editUser = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        register=findViewById(R.id.registerLink);

        SharedPreferences sharedPreferences = getSharedPreferences("register", MODE_PRIVATE);
        String UN = sharedPreferences.getString("Username", "");
        String PS = sharedPreferences.getString("Password", "");
        boolean flag = sharedPreferences.getBoolean("isLoggedIn", false);


        if (flag) {
            Intent mainActivity = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(mainActivity);
            finish();
        }
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent register =new Intent(LoginActivity.this,Register.class);
                startActivity(register);
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editUser.getText().toString().trim();
                String password = editPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Username or password should not be empty", Toast.LENGTH_SHORT).show();
                }
                else if (username.equals(UN) && password.equals(PS)) {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.apply();

                    Intent mainActivity = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(mainActivity);
                    finish();
                }
                else {
                    Toast.makeText(LoginActivity.this, "UN: " + UN + " PS: " + PS, Toast.LENGTH_LONG).show();

                    Toast.makeText(LoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
