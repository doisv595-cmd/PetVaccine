package com.example.petvaccine.model;

import java.io.Serializable;

public class Animal implements Serializable {
    // 1. Variáveis privadas (o "cadeado")
    private String nome;
    private String tipo;
    private String vacina;
    private String data;

    // 2. Construtor (como você cria o animal)
    public Animal(String nome, String tipo, String vacina, String data) {
        this.nome = nome;
        this.tipo = tipo;
        this.vacina = vacina;
        this.data = data;
    }

    // 3. GETTERS (as "chaves" para ler os dados - OBRIGATÓRIO)
    public String getNome() { return nome; }
    public String getEspecie() { return tipo; } // Usaremos getEspecie para o Adapter e Detalhe
    public String getVacina() { return vacina; }
    public String getData() { return data; }
}