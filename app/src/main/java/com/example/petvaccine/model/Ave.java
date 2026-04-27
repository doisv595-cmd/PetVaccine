package com.example.petvaccine.model;

public class Ave extends Animal {

    // Construtor da Ave que recebe os dados e repassa para o pai (Animal)
    public Ave(String nome, String vacina, String data) {
        // "Ave" é passado fixo como a espécie
        super(nome, "Ave", vacina, data);
    }

    // Você pode adicionar métodos específicos para aves aqui, se precisar
}