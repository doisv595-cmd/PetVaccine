package com.example.petvaccine;

import android.content.Intent;
import android.os.Bundle;
import com.example.petvaccine.model.Animal;
import com.example.petvaccine.adapter.AnimalAdapter;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AnimalAdapter adapter;
    ArrayList<Animal> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        lista = new ArrayList<>();

        lista.add(new Animal("Rex", "Raiva", "10/04/2026"));
        lista.add(new Animal("Mimi", "V8", "12/04/2026"));
        lista.add(new Animal("Thor", "V10", "15/04/2026"));

        adapter = new AnimalAdapter(lista);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}