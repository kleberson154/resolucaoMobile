package com.adryel.desafio_tarefa03.DB;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "checklist.db";
    private static final int VERSION = 2;

    public BancoHelper(Context context) {
        super(context, DB_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE user (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT," +
                "password TEXT)");
        db.execSQL("CREATE TABLE item (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT," +
                "categoria TEXT," +
                "pronto INTEGER," +
                "fotoUri TEXT," +
                "userId INTEGER," +
                "FOREIGN KEY(userId) REFERENCES user(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS item");
        db.execSQL("DROP TABLE IF EXISTS user");
        onCreate(db);
    }

    public boolean existeUsuario(String emailInput) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT id FROM user WHERE email = ?";
        String[] selectionArgs = { emailInput };
        var cursor = db.rawQuery(query, selectionArgs);
        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }

    public boolean login(String emailInput, String passwordInput) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT id FROM user WHERE email = ? AND password = ?";
        String[] selectionArgs = { emailInput, passwordInput };
        var cursor = db.rawQuery(query, selectionArgs);
        boolean isValid = cursor.moveToFirst();
        cursor.close();
        db.close();
        return isValid;
    }

    public void createUser(String emailInput, String passwordInput) {
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "INSERT INTO user (email, password) VALUES (?, ?)";
        Object[] bindArgs = { emailInput, passwordInput };
        db.execSQL(query, bindArgs);
        db.close();
    }

    public int getUserIdByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT id FROM user WHERE email = ?";
        String[] selectionArgs = { email };
        var cursor = db.rawQuery(query, selectionArgs);
        int userId = -1;
        if (cursor.moveToFirst()) {
            userId = cursor.getInt(0);
        }
        cursor.close();
        return userId;
    }
}



