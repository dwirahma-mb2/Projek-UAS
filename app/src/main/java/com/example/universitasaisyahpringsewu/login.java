package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class login extends AppCompatActivity {

    EditText username, password;
    Button btnlogin;
    TextView forgetpw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        btnlogin = findViewById(R.id.btnlogin);
        forgetpw = findViewById(R.id.forgetpw);

        btnlogin.setOnClickListener(v -> {
            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(login.this,
                        "Username dan Password wajib diisi",
                        Toast.LENGTH_SHORT).show();
            } else {

                SharedPreferences prefs =
                        getSharedPreferences("USER_LOGIN", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();

                editor.putString("npm", user);
                editor.putString("nama", "Lulu Anjeli");
                editor.putString("prodi", "Teknik Informatika");
                editor.putString("semester", "5");
                editor.putString("angkatan", "2023");
                editor.putString("email", "luluanjeli@gmail.com");
                editor.putString("nohp", "0812-3456-7890");

                editor.apply(); // WAJIB

                Intent intent = new Intent(login.this, beranda.class);
                intent.putExtra("username", user);
                intent.putExtra("password", pass);
                startActivity(intent);
                finish();
            }
        });
    }
}
