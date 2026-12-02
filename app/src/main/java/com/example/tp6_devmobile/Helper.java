package com.example.tp6_devmobile;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Helper extends SQLiteOpenHelper {
    public Helper(@Nullable Context context) {
        super(context, "productManager", null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE produit (_id INTEGER PRIMARY KEY, nom TEXT, prix REAL)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS produit");//execSQL pour les requêtes qui ne retournent pas de résultats
        onCreate(db);//appeler la méthode onCreate pour recréer la table
    }
    public void insertProduct(Produit p){
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues cv= new ContentValues();//contentValues(3ème paramétre de la methode insert,il doit avoir les occurences que nous allons inserer dans la table
        cv.put("nom",p.getNom());
        cv.put("prix",p.getPrix());
        db.insert("produit",null,cv);
        db.close();
    }
    public void updateProduct(Produit p){
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues cv= new ContentValues();
        cv.put("nom",p.getNom());
        cv.put("prix",p.getPrix());
        //invocation de la méthode update
        db.update("produit",cv, "_id=?",new String[]{ String.valueOf(p.getId())});
        db.close();
    }
    public void deleteProduct(int id){
        //Créer une instance de SQLiteDatabase
        SQLiteDatabase db=this.getWritableDatabase();
        db.delete("produit", "_id=?",new String[]{String.valueOf(id)} );
        db.close();
    }
    public Cursor getAllProducts(){
        SQLiteDatabase db=this.getReadableDatabase();
        //stocker le resultat de la requete select dans cursor
        Cursor c=db.rawQuery("SELECT * FROM products",null);
        return c;
    }
    public Produit getOneProduct(int id){
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor c = db.query("product",new String[]{"_id","nom","prix"},"_id=?",
                new String[]{String.valueOf(id)},null,null,null);
        c.moveToFirst();
        Produit p=new Produit(c.getInt(0), c.getString(1),c.getDouble(2) );
        return p;
    }
}