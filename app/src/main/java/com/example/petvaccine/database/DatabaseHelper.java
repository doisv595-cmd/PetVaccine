package com.example.petvaccine.database;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class  DatabaseHelper extends SQLiteOpenHelper {

    // Nome do banco
    private static final String DATABASE_NAME = "petvaccine.db";

    // Versão do banco
    private static final int DATABASE_VERSION = 1;

    // Nome da tabela
    public static final String TABLE_ANIMAL = "animal";

    // Colunas
    public static final String COL_ID = "id";
    public static final String COL_NOME = "nome";
    public static final String COL_TIPO = "tipo";

    // Construtor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Criação do banco
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_ANIMAL + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOME + " TEXT, "
                + COL_TIPO + " TEXT"
                + ")";
        db.execSQL(CREATE_TABLE);
    }

    // Atualização do banco
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANIMAL);
        onCreate(db);
    }

    // INSERIR animal
    public long inserirAnimal(String nome, String tipo) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NOME, nome);
        values.put(COL_TIPO, tipo);

        long id = db.insert(TABLE_ANIMAL, null, values);
        db.close();

        return id;
    }

    // LISTAR todos os animais
    public List<String> listarAnimais() {
        List<String> lista = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ANIMAL, null);

        if (cursor.moveToFirst()) {
            do {
                String nome = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOME));
                String tipo = cursor.getString(cursor.getColumnIndexOrThrow(COL_TIPO));

                lista.add(nome + " (" + tipo + ")");
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }

    // ATUALIZAR animal
    public int atualizarAnimal(int id, String nome, String tipo) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NOME, nome);
        values.put(COL_TIPO, tipo);

        int rows = db.update(TABLE_ANIMAL, values, COL_ID + "=?",
                new String[]{String.valueOf(id)});

        db.close();
        return rows;
    }

    // DELETAR animal
    public void deletarAnimal(int id) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(TABLE_ANIMAL, COL_ID + "=?",
                new String[]{String.valueOf(id)});

        db.close();
    }
}