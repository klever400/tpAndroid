package com.example.app2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AlertDialog;


public class Atelier4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier4);

        ImageView btn_home4 = findViewById(R.id.btn_home4);
        btn_home4.setOnClickListener(v -> finish());

        // Toast court
        Button btn1 = findViewById(R.id.btn_toast_leger4);
        btn1.setOnClickListener(v -> {
            Toast.makeText(this, "Ceci est un toast court", Toast.LENGTH_SHORT).show();
        });

        // Toast long
        Button btn2 = findViewById(R.id.btn_toast_dure4);
        btn2.setOnClickListener(v -> {
            Toast.makeText(this, "Ceci est un toast qui dure plus longtemps", Toast.LENGTH_LONG).show();
        });

        // Boîte de dialogue (1 bouton)
        Button btn3 = findViewById(R.id.btn_dialog1_4);
        btn3.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Information")
                    .setMessage("Ceci est une boîte de dialogue simple.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        // Boîte de dialogue (2 boutons)
        Button btn4 = findViewById(R.id.btn_dialog2_4);
        btn4.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Confirmation")
                    .setMessage("Voulez-vous vraiment continuer ?")
                    .setPositiveButton("Oui",null)
                    .setNegativeButton("Non", null)
                    .show();
        });

        // Boîte de dialogue (3 boutons)
        Button btn5 = findViewById(R.id.btn_dialog3_4);
        btn5.setOnClickListener(v -> {
            // Création de la zone de saisie
            final android.widget.EditText input = new android.widget.EditText(this);
            input.setHint("Entrez votre texte ici");

            new AlertDialog.Builder(this)
                    .setTitle("Saisie de données")
                    .setMessage("Veuillez remplir le champ ci-dessous :")
                    .setView(input)
                    .setPositiveButton("Option A", (d, w) -> {
                        String texte = input.getText().toString();
                        Toast.makeText(this, "Vous avez saisi : " + texte, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Option B",null)
                    .setNeutralButton("Annuler", null)
                    .show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}