package com.example.petvaccine.model;

public class Cao extends Animal {

    public Cao(String nome, String tipo) {
        super(nome, tipo, "");
    }

    @Override
    public String calcularImpacto() {
        return "Vacina canina protege contra doenças.";
    }
}