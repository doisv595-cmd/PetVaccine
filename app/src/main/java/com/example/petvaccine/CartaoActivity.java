package com.example.petvaccine;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CartaoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cartao);

        TextView txtNome = findViewById(R.id.txtNomeCartao);
        TextView txtTipo = findViewById(R.id.txtTipoCartao);
        TextView txtVacinas = findViewById(R.id.txtVacinas);
        TextView txtData = findViewById(R.id.txtData);

        // 🔥 RECEBER DADOS
        String nome = getIntent().getStringExtra("nome");
        String tipo = getIntent().getStringExtra("tipo");

        txtNome.setText("🐾 " + nome);
        txtTipo.setText("Tipo: " + tipo);

        // 🔥 DATA AUTOMÁTICA
        String data = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(new Date());
        txtData.setText("Data: " + data);

        // 🔥 VACINAS
        if (tipo.contains("cachorro")) {
            txtVacinas.setText("✔ Raiva\n✔ V8\n✔ V10");

        } else if (tipo.contains("gato")) {
            txtVacinas.setText("✔ Tríplice Felina");

        } else if (tipo.contains("ave")) {
            txtVacinas.setText("✔ Newcastle");

        } else if (tipo.contains("reptil")) {
            txtVacinas.setText("✔ Cuidados específicos");

        } else {
            txtVacinas.setText("✔ Consulte um veterinário");
        }
    }
}