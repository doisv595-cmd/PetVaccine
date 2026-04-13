package com.example.petvaccine.utils;

public class ValidacaoUtils {

    // ✔ Verifica se texto está vazio
    public static boolean isCampoVazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    // ✔ Valida nome
    public static boolean validarNome(String nome) {
        return !isCampoVazio(nome) && nome.length() >= 2;
    }

    // ✔ Valida data (simples)
    public static boolean validarData(String data) {
        return !isCampoVazio(data);
    }

    // ✔ Valida ID
    public static boolean validarId(int id) {
        return id > 0;
    }
}