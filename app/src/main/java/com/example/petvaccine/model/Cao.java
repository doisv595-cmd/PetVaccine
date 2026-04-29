package com.example.petvaccine.model;

public class Cao extends Animal {
    public Cao(String nome, String vacina, String data) {
        super(nome, vacina, data);
    }

    @Override
    public String getEmoji() {
        return "🐶";
    }

    @Override
    public String getEspecie() {
        return "Cão";
    }
}