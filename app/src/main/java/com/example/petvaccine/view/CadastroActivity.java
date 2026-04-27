package com.example.petvaccine.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;

public class CadastroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        // Agora os IDs batem com o seu XML:
        EditText editNome = findViewById(R.id.editNomeAnimal);
        EditText editTipo = findViewById(R.id.editTipoAnimal);
        Button btnSalvar = findViewById(R.id.btnSalvarPet);

        btnSalvar.setOnClickListener(v -> {
            String nome = editNome.getText().toString();
            String tipo = editTipo.getText().toString().toLowerCase();

            // Abre a CartaoActivity passando os dados
            Intent intent = new Intent(this, CartaoActivity.class);
            intent.putExtra("nome", nome);
            intent.putExtra("tipo", tipo);

            startActivity(intent);
        });
    }
}