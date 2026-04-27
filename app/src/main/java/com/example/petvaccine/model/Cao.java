package com.example.petvaccine.model;

public class Cao extends Animal {

    public Cao(String nome, String vacina, String data) {
        // Passa "Cão" como a espécie fixa
        super(nome, "Cão", vacina, data);
    }
}