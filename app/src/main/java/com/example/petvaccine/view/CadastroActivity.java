package com.example.petvaccine.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;

public class CadastroActivity extends AppCompatActivity {

    // 1. Declaração das variáveis
    private EditText editNome, editEspecie, editVacina, editData;
    private Button btnSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        // 2. VINCULAÇÃO (AQUI ESTAVA O ERRO: Usei os nomes exatos da sua foto do XML)
        editNome = findViewById(R.id.editNomeAnimal);
        editEspecie = findViewById(R.id.editTipoAnimal);
        editVacina = findViewById(R.id.editVacina);
        editData = findViewById(R.id.editData);
        btnSalvar = findViewById(R.id.btnSalvarPet);

        // 3. Ação do Botão
        btnSalvar.setOnClickListener(v -> {
            String n = editNome.getText().toString();
            String e = editEspecie.getText().toString();
            String va = editVacina.getText().toString();
            String d = editData.getText().toString();

            if (!n.isEmpty() && !e.isEmpty()) {
                Animal pet = new Animal(n, e, va, d);
                Toast.makeText(this, "Pet " + pet.getNome() + " salvo!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Preencha Nome e Tipo!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}