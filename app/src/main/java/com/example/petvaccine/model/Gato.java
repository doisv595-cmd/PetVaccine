package com.example.petvaccine.model;

public class Gato extends Animal {

    public Gato(int id, String nome, String data) {
        super(id, nome, data);
    }

    @Override
    public String calcularImpacto() {
        return "Vacina felina evita doenças como leucemia felina.";
    }
}