package com.example.petvaccine.model;

import java.io.Serializable;

public class Animal implements Serializable {

    private String nome;
    private String vacina;
    private String data;

    public Animal() {
    }

    public Animal(String nome, String vacina, String data) {
        this.nome = nome;
        this.vacina = vacina;
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getVacina() {
        return vacina;
    }

    public void setVacina(String vacina) {
        this.vacina = vacina;
    }

    public String getData() {
        return data;
    }

    public String calcularImpacto() {
        return "";
    }

    public void setData(String data) {
        this.data = data;
    }
}