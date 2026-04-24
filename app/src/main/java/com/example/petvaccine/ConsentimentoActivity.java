package com.example.petvaccine;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ConsentimentoActivity extends AppCompatActivity {

    Button btnAceitar, btnRecusar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consentimento);

        btnAceitar = findViewById(R.id.btnAceitar);
        btnRecusar = findViewById(R.id.btnRecusar);

        btnAceitar.setOnClickListener(v -> {
            Intent intent = new Intent(ConsentimentoActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        btnRecusar.setOnClickListener(v -> {
            finish(); // fecha o app
        });
    }
}