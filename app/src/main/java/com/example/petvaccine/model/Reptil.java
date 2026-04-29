package com.example.petvaccine.model;

public class Reptil extends Animal {
    public Reptil(String nome, String vacina, String data) {
        super(nome, vacina, data);
    }

    @Override
    public String getEmoji() {
        return "🦎";
    }

    @Override
    public String getEspecie() {
        return "Réptil";
    }
}