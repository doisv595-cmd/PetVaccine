package com.example.petvaccine.data;

import com.example.petvaccine.model.Animal;
import java.util.ArrayList;

public class DataStore {
    public static ArrayList<Animal> listaAnimais = new ArrayList<>();

    static {
        // Agora com 4 parâmetros: Nome, Espécie, Vacina, Data
        listaAnimais.add(new Animal("Rex", "Cachorro", "V8", "10/10/2026"));
        listaAnimais.add(new Animal("Mimi", "Gato", "Raiva", "15/11/2026"));
    }
}