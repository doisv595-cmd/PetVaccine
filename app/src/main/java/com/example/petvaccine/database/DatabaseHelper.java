package com.example.petvaccine;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PetVaccine.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Cria a tabela para salvar os animais
        String createTable = "CREATE TABLE animais (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, tipo TEXT, vacina TEXT, data TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS animais");
        onCreate(db);
    }

    // Método para salvar o animal no banco
    public void salvarAnimal(String nome, String tipo, String vacina, String data) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nome", nome);
        values.put("tipo", tipo);
        values.put("vacina", vacina);
        values.put("data", data);
        db.insert("animais", null, values);
        db.close();
    }
}