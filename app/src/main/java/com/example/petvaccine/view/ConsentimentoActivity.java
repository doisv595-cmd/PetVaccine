package com.example.petvaccine.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petvaccine.R;
import com.example.petvaccine.view.MainActivity; // ✅ IMPORT CORRETO

public class ConsentimentoActivity extends AppCompatActivity {

    private CheckBox checkTermos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ primeiro seta o layout
        setContentView(R.layout.activity_consentimento);

        // ✅ depois pega o componente
        checkTermos = findViewById(R.id.checkTermos);
    }

    // botão "Aceitar"
    public void aceitarTermos(View view) {

        if (checkTermos != null && checkTermos.isChecked()) {

            // ✅ INTENT CORRETO
            Intent intent = new Intent(ConsentimentoActivity.this, MainActivity.class);
            startActivity(intent);

            finish(); // fecha essa tela

        } else {
            // ✅ TOAST CORRETO
            Toast.makeText(this, "Você precisa aceitar os termos!", Toast.LENGTH_SHORT).show();
        }
    }
}