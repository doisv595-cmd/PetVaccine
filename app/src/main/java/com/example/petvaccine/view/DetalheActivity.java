package com.example.petvaccine.view;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;

import java.io.Serializable;

public class DetalheActivity extends AppCompatActivity {

    private TextView txtNomeDetalhe;
    private Button btnVoltar;
    private Animal animal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes);

        txtNomeDetalhe = findViewById(R.id.txtNomeDetalhe);
        btnVoltar = findViewById(R.id.btnVoltar);

        // Recuperação moderna de objetos Serializáveis
        if (getIntent() != null && getIntent().hasExtra("animal")) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                // Forma nova (Android 13+)
                animal = getIntent().getSerializableExtra("animal", Animal.class);
            } else {
                // Forma antiga (mantida para compatibilidade com celulares velhos)
                @SuppressWarnings("deprecation")
                Serializable serializable = getIntent().getSerializableExtra("animal");
                if (serializable instanceof Animal) {
                    animal = (Animal) serializable;
                }
            }
        }

        if (animal != null) {
            String informacoes = animal.getEmoji() + " Pet: " + animal.getNome() +
                    " (" + animal.getEspecie() + ")\n" +
                    "💉 Vacina: " + animal.getVacina() + "\n" +
                    "📅 Data: " + animal.getData();
            txtNomeDetalhe.setText(informacoes);
        }

        btnVoltar.setOnClickListener(v -> finish());
    }
}