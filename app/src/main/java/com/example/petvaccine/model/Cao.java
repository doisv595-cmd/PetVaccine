package com.example.petvaccine.model;

public class Cao extends Animal {

    public Cao(int id, String nome, String data) {
        super(id, nome, data);
    }

    @Override
    public String calcularImpacto() {
        return "Vacina canina protege contra doenças como raiva.";
    }
}