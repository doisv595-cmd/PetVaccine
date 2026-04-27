package com.example.petvaccine.view;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;

public class DetalheActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes);

        TextView txtNomeDetalhe = findViewById(R.id.txtNomeDetalhe);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        Animal animal = null;

        // Recuperação segura do objeto enviado pela Intent
        if (getIntent() != null && getIntent().hasExtra("animal")) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                animal = getIntent().getSerializableExtra("animal", Animal.class);
            } else {
                animal = (Animal) getIntent().getSerializableExtra("animal");
            }
        }

        if (animal != null) {
            // USANDO OS GETTERS PARA EVITAR O ERRO DE "PRIVATE ACCESS"
            txtNomeDetalhe.setText(
                    "🐶 Pet: " + animal.getNome() + " (" + animal.getEspecie() + ")\n" +
                            "💉 Vacina: " + animal.getVacina() + "\n" +
                            "📅 Data: " + animal.getData()
            );
        }

        btnVoltar.setOnClickListener(v -> finish());
    }
}