package com.example.filmes;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;

public class FilmesHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "meubanco.db";private static final int DATABASE_VERSION = 1;
    // Nome da tabela e colunas – Para o caso de tabela únicaprivate static final String TABLE_NAME = "usuarios";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITULO = "titulo";

    private static final String COLUMN_DIRETOR = "diretor";
    private static final String COLUMN_GENERO = "genero";
    private static final int COLUMN_ANO = 0;

    public FilmesHelper(Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteOpenHelper db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "+ COLUMN_NOME + " TEXT, "
                + COLUMN_EMAIL + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

}
