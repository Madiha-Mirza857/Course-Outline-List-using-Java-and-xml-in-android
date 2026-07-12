package com.example.androidtut;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Register extends BaseActivity {

    Button register;
    EditText editusername, editpassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        SharedPreferences sharedPreferences = getSharedPreferences("register", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        register = findViewById(R.id.btnRegister);
        editusername = findViewById(R.id.editUsername);
        editpassword = findViewById(R.id.editPassword);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editusername.getText().toString().trim();
                String password = editpassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(Register.this, "Username or password should not be empty", Toast.LENGTH_SHORT).show();
                }
                else if (password.length() < 8) {
                    Toast.makeText(Register.this, "Password length should be 8 or more", Toast.LENGTH_SHORT).show();
                }

                else {
                    editor.putString("Username", username);
                    editor.putString("Password", password);
                    editor.putBoolean("isLoggedIn", false);
                    editor.apply();
                    Toast.makeText(Register.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
