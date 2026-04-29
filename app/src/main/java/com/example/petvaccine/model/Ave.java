package com.example.petvaccine.model;

public class Ave extends Animal {

    public Ave(String nome, String vacina, String data) {
        super(nome, vacina, data);
    }

    @Override
    public String getEmoji() {
        return "🦜";
    }

    @Override
    public String getEspecie() {
        return "Ave";
    }
}