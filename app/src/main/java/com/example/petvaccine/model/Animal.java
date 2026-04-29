package com.example.petvaccine.model;

import java.io.Serializable;

public abstract class Animal implements Serializable {
    private String nome;
    private String vacina;
    private String data;

    public Animal(String nome, String vacina, String data) {
        this.nome = nome;
        this.vacina = vacina;
        this.data = data;
    }

    // Métodos abstratos que as classes filhas (Cao, Gato) devem implementar
    public abstract String getEmoji();
    public abstract String getEspecie();

    // Getters e Setters
    public String getNome() { return nome; }
    public String getVacina() { return vacina; }
    public String getData() { return data; }
}