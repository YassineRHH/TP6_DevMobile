package com.example.tp6_devmobile;

public class listeProduit {

    h = new Helper(listeProduit.this);
    ls=findViewById(R.id.lst);
    Cursor c=h.getAllProducts();
    SimpleCursorAdapter adapter=new SimpleCursorAdapter(listeProduit.this,R.layout.item,c,new String[]{c.getColumnName(0),(c.getColumnName(1)),c.getColumnName(2)},new int[]{R.id.id,R.id.nom,R.id.prix},1);
        ls.setAdapter(adapter);

}
