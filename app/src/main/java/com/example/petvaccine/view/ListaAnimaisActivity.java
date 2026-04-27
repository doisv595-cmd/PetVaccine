package com.example.petvaccine.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;
import com.example.petvaccine.model.AnimalAdapter;
import com.example.petvaccine.model.Ave;
import com.example.petvaccine.model.Cao;
import com.example.petvaccine.model.Gato;
import com.example.petvaccine.model.Reptil;

import java.util.ArrayList;
import java.util.List;

public class ListaAnimaisActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnimalAdapter adapter;
    private List<Animal> listaAnimais = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Certifique-se de que o nome do layout abaixo está correto (activity_lista_animais.xml)
        setContentView(R.layout.activity_lista_animais);

        // 1. Inicializar o componente de UI
        recyclerView = findViewById(R.id.recyclerViewAnimais);

        // 2. Criar a base de dados de teste
        this.criarAnimaisExemplo();

        // 3. Configurar o Adapter
        adapter = new AnimalAdapter(listaAnimais);

        // 4. Configurar o RecyclerView
        // Define o gerenciador de layout (lista vertical simples)
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(layoutManager);

        // Melhora a performance se o tamanho da lista for fixo
        recyclerView.setHasFixedSize(true);

        // Define o adapter no RecyclerView
        recyclerView.setAdapter(adapter);
    }

    private void criarAnimaisExemplo() {
        // Agora passando os 4 parâmetros: Nome, Vacina e Data (a Espécie é automática)
        listaAnimais.add(new Cao("Rex", "V10", "20/04/2026"));
        listaAnimais.add(new Gato("Mingau", "V5", "25/04/2026"));
        listaAnimais.add(new Ave("Louro", "Psitacose", "10/03/2026"));
        listaAnimais.add(new Reptil("Dino", "Complexo Vitamínico", "15/04/2026"));
        listaAnimais.add(new Cao("Thor", "Antirrábica", "01/05/2026"));
    }
}