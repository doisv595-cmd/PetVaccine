package com.example.petvaccine.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Encontra o botão no seu layout activity_main.xml
        Button btnAceitar = findViewById(R.id.btnAceitar);

        // 2. Configura o que acontece ao clicar no botão
        btnAceitar.setOnClickListener(v -> {
            irParaCadastro();
        });
    }

    // 3. Função que faz a troca de tela
    private void irParaCadastro() {
        // CORREÇÃO: CadastroActivity (com O) para bater com o nome do seu arquivo
        Intent intent = new Intent(this, CadastroActivity.class);
        startActivity(intent);

        // Fecha a MainActivity para ela não ficar rodando por trás
        finish();
    }
}