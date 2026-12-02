package com.example.tp6_devmobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText nom,prix;
    Button b;
    Helper h=new Helper(MainActivity.this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        nom= findViewById(R.id.nom);
        prix= findViewById(R.id.prix);
        b= findViewById(R.id.add);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Produit p=new Produit(nom.getText().toString(),Double.parseDouble(String.valueOf(prix.getText()).toString()));
                h.insertProduct(p);
                Intent i=new Intent(MainActivity.this, listeProduit.class);
                startActivity(i);
            }
        });
    }
}
}
