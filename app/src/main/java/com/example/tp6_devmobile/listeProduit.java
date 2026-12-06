package com.example.tp6_devmobile;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class listeProduit extends AppCompatActivity {
    Helper h;
    ListView ls;
    SimpleCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_produit);

        h = new Helper(listeProduit.this);
        ls = findViewById(R.id.lst);

        adapter = new SimpleCursorAdapter(
                listeProduit.this,
                R.layout.item,
                null,
                new String[]{"_id", "nom", "prix"},
                new int[]{R.id.id, R.id.nom, R.id.prix},
                0
        );
        ls.setAdapter(adapter);

        ls.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(listeProduit.this, DetailProduit.class);
                intent.putExtra("id", String.valueOf(id));
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null && h != null) {
            Cursor newCursor = h.getAllProducts();
            adapter.changeCursor(newCursor);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (adapter != null && adapter.getCursor() != null) {
            adapter.getCursor().close();
        }
        if (h != null) {
            h.close();
        }
    }
}