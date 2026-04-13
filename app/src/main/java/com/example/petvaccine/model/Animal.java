package com.example.petvaccine.model;

public abstract class Animal {

    private int id;
    private String nome;
    private String data;

    public Animal(int id, String nome, String data) {
        this.id = id;
        this.nome = nome;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getData() {
        return data;
    }

    public abstract String calcularImpacto();
}