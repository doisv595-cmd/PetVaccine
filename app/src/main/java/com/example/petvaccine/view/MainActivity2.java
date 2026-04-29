package com.example.petvaccine.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.petvaccine.R;
import com.example.petvaccine.adapter.AnimalAdapter; // IMPORT CORRETO AQUI
import com.example.petvaccine.model.Animal;
import com.example.petvaccine.model.Cao;
import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    public static ArrayList<Animal> listaAnimais = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        if (listaAnimais.isEmpty()) {
            listaAnimais.add(new Cao("Rex", "V10", "10/10/2026"));
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerAnimais);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        AnimalAdapter adapter = new AnimalAdapter(listaAnimais);
        recyclerView.setAdapter(adapter);
    }
}