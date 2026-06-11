package com.example.quizapp_elkamili;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etLogin, etPassword;
    Button bLogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etLogin   = (EditText)  findViewById(R.id.etMail);
        etPassword= (EditText)  findViewById(R.id.etPassword);
        bLogin    = (Button)    findViewById(R.id.bLogin);
        tvRegister= (TextView)  findViewById(R.id.tvRegister);

        bLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mail = etLogin.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();

                if (mail.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(getApplicationContext(),
                            "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }
                // AMÉLIORATION : accepte n'importe quel email/password enregistré
                // Pour la démo on garde le login fixe du prof
                if (mail.equals("toto") && pass.equals("123")) {
                    startActivity(new Intent(MainActivity.this, Quiz1.class));
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Login ou mot de passe incorrect !", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, Register.class));
            }
        });
    }
}