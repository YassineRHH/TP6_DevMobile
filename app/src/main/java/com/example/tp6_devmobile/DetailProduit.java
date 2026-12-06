package com.example.tp6_devmobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailProduit extends AppCompatActivity {
    EditText nom, prix;
    Button modi, sup;
    int productId;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.details_produit);

        h = new Helper(DetailProduit.this);
        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        modi = findViewById(R.id.modi);
        sup = findViewById(R.id.sup);

        String idStr = getIntent().getStringExtra("id");
        if (idStr == null) {
            finish();
            return;
        }

        try {
            productId = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            finish();
            return;
        }

        Produit p = h.getOneProduct(productId);
        if (p != null) {
            nom.setText(p.getNom());
            prix.setText(String.valueOf(p.getPrix()));
        } else {
            Toast.makeText(this, "Produit introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        modi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomStr = nom.getText().toString().trim();
                String prixStr = prix.getText().toString().trim();

                if (nomStr.isEmpty() || prixStr.isEmpty()) {
                    Toast.makeText(DetailProduit.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double prixVal = Double.parseDouble(prixStr);
                    if (prixVal <= 0) {
                        Toast.makeText(DetailProduit.this, "Le prix doit être supérieur à 0", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Produit pr = new Produit(productId, nomStr, prixVal);
                    h.updateProduct(pr);
                    Toast.makeText(DetailProduit.this, "Produit modifié", Toast.LENGTH_SHORT).show();
                    finish();
                } catch (NumberFormatException e) {
                    Toast.makeText(DetailProduit.this, "Prix invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        sup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                h.deleteProduct(productId);
                Toast.makeText(DetailProduit.this, "Produit supprimé", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}