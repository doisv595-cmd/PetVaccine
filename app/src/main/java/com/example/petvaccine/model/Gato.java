package com.example.petvaccine.model;

public class Gato extends Animal {
    public Gato(String nome, String vacina, String data) {
        super(nome, vacina, data);
    }

    @Override
    public String getEmoji() { return "🐱"; }

    @Override
    public String getEspecie() { return "Gato"; }
}