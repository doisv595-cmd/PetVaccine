package com.example.petvaccine.model;

public class Gato extends Animal {

    public Gato(String nome, String vacina, String data) {
        // Passa "Gato" como a espécie fixa
        super(nome, "Gato", vacina, data);
    }
}