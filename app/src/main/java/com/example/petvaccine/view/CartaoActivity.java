package com.example.petvaccine.view; // AJUSTE PARA O NOME DO SEU PROJETO

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.petvaccine.R;

public class CartaoActivity extends AppCompatActivity {

    private TextView txtNome, txtTipo, txtVacinas, txtData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cartao);

        txtNome = findViewById(R.id.txtNomeCartao);
        txtTipo = findViewById(R.id.txtTipoCartao);
        txtVacinas = findViewById(R.id.txtVacinas);
        txtData = findViewById(R.id.txtData);

        if (getIntent().getExtras() != null) {
            Bundle dados = getIntent().getExtras();
            txtNome.setText(dados.getString("nome", "Sem nome"));
            txtTipo.setText(dados.getString("tipo", "Sem tipo"));
            txtVacinas.setText(dados.getString("vacinas", "Sem vacinas"));
            txtData.setText(dados.getString("data", "00/00/0000"));
        }
    }
}