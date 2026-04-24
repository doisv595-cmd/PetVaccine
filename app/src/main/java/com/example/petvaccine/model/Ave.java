package com.example.petvaccine.model;

public class Ave extends Animal {

    public Ave(String nome, String vacina, String data) {
        super(nome, vacina, data);
    }

    @Override
    public String calcularImpacto() {
        return "Vacinação de aves previne doenças.";
    }
}