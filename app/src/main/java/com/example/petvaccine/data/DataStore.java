package com.example.petvaccine.data;

import com.example.petvaccine.model.Animal;
import com.example.petvaccine.model.Cao; // Importe a classe Cao
// import com.example.petvaccine.model.Gato; // Importe Gato se já tiver criado

import java.util.ArrayList;

public class DataStore {
    public static ArrayList<Animal> listaAnimais = new ArrayList<>();

    static {
        // Você não pode dar "new Animal". Use "new Cao" ou "new Gato".
        listaAnimais.add(new Cao("Rex", "V8", "10/10/2026"));
        listaAnimais.add(new Cao("Mimi", "Gripe", "12/12/2026"));
    }
}