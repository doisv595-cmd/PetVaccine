package com.example.petvaccine;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petvaccine.model.Animal; // ✔️ único import de Animal (correto)

import java.io.Serializable;

public class DetalheActivity extends AppCompatActivity {

    TextView nome;
    TextView vacina;
    TextView data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes);

        nome = findViewById(R.id.dNome);
        vacina = findViewById(R.id.dVacina);
        data = findViewById(R.id.dData);

        Serializable s = getIntent().getSerializableExtra("animal");
        Animal animal = (Animal) s;

        if (animal != null) {
            nome.setText(animal.getNome());
            vacina.setText(animal.getVacina());
            data.setText(animal.getData());
        }
    }
}