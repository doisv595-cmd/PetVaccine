package com.example.petvaccine.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;

public class CadastroActivity extends AppCompatActivity {

    private EditText editNome, editTipo, editVacina, editData;
    private Button btnSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        editNome = findViewById(R.id.editNomeAnimal);
        editTipo = findViewById(R.id.editTipoAnimal);
        editVacina = findViewById(R.id.editVacina);
        editData = findViewById(R.id.editData);
        btnSalvar = findViewById(R.id.btnSalvarPet);

        btnSalvar.setOnClickListener(v -> {
            // No futuro, aqui entra o salvamento no SQLite
            Intent intent = new Intent(this, MainActivity2.class);
            startActivity(intent);
            finish();
        });
    }
}