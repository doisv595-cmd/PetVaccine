package com.example.petvaccine.view;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Verificamos se o usuário já aceitou os termos no passado
        SharedPreferences pref = getSharedPreferences("config", MODE_PRIVATE);
        boolean aceitou = pref.getBoolean("termos", false);

        if (aceitou) {
            // Se já aceitou, pula direto para a tela de Cadastro
            irParaCadastro();
            return;
        }

        // 2. Define o layout (Faz a tela deixar de ser branca)
        setContentView(R.layout.activity_main);

        // 3. Configura o botão de aceitar
        Button btnAceitar = findViewById(R.id.btnAceitar);

        btnAceitar.setOnClickListener(v -> {
            // Salva a preferência para não pedir de novo
            pref.edit().putBoolean("termos", true).apply();

            // Abre a tela de Cadastro conforme seu novo fluxo
            irParaCadastro();
        });
    }

    private void irParaCadastro() {
        // Mudamos aqui para abrir a CadastroActivity como você pediu
        Intent intent = new Intent(this, CadastroActivity.class);
        startActivity(intent);

        // Fecha a tela de termos para que ela não volte ao clicar em 'voltar'
        finish();
    }
}