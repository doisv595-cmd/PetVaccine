package com.example.petvaccine.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.petvaccine.R;
import com.example.petvaccine.adapter.AnimalAdapter; // Importe da pasta correta
import com.example.petvaccine.model.Animal;
import com.example.petvaccine.model.Cao;
import java.util.ArrayList;
import java.util.List;

public class ListaAnimaisActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnimalAdapter adapter;
    private List<Animal> listaAnimais = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_animais);

        recyclerView = findViewById(R.id.recyclerViewAnimais);

        // CORREÇÃO: Usando a classe Cao no lugar da abstrata Animal
        listaAnimais.add(new Cao("Rex", "V10", "12/05/2023"));
        listaAnimais.add(new Cao("Thor", "Antirrábica", "01/10/2022"));

        // Inicializa o adapter com a lista
        adapter = new AnimalAdapter(listaAnimais);

        // Configura o RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(adapter);
    }
}