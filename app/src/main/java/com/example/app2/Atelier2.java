package com.example.app2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier2 extends AppCompatActivity {
    String operationChoisie = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier2);

        EditText e1 = findViewById(R.id.e1);
        EditText e2 = findViewById(R.id.e2);
        TextView resultat = findViewById(R.id.txtcalculresultat);

        Button btnplus = findViewById(R.id.btnplus);
        Button btnmoins = findViewById(R.id.btnmoins);
        Button btnfois = findViewById(R.id.btnfois);
        Button btndivise = findViewById(R.id.btndivise);
        Button btnegal = findViewById(R.id.btnegal);
        Button btncls = findViewById(R.id.btncls);

        ImageView btn_home2 = findViewById(R.id.btn_home2);

        btn_home2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        btnplus.setOnClickListener(v -> selectionnerOp(btnplus, "+"));
        btnmoins.setOnClickListener(v -> selectionnerOp(btnmoins, "-"));
        btnfois.setOnClickListener(v -> selectionnerOp(btnfois, "*"));
        btndivise.setOnClickListener(v -> selectionnerOp(btndivise, "/"));

        btnegal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!operationChoisie.equals("")) {
                    calculer(e1, e2, resultat, operationChoisie);
                    operationChoisie = "";
                } else {
                    resultat.setText("");
                }
            }
        });

        btncls.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                e1.setText("");
                e2.setText("");
                resultat.setText("");

                Button btnplus = findViewById(R.id.btnplus);
                Button btnmoins = findViewById(R.id.btnmoins);
                Button btnfois = findViewById(R.id.btnfois);
                Button btndivise = findViewById(R.id.btndivise);

                Button[] boutons = {btnplus, btnmoins, btnfois, btndivise};

                for (Button b : boutons) {
                    b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#7491C7")));
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void calculer(EditText e1, EditText e2, TextView resView, String op) {
        int n1 = Integer.parseInt(e1.getText().toString());
        int n2 = Integer.parseInt(e2.getText().toString());

        if (op.equals("/")) {
            if (n2 != 0) {
                int res = n1 / n2;
                resView.setTextSize(24);
                resView.setText(String.valueOf(res));
            } else {
                resView.setTextSize(14);
                resView.setText("Erreur : Division par zéro");
            }
            return;
        }

        int res = 0;
        if (op.equals("+")) res = n1 + n2;
        else if (op.equals("-")) res = n1 - n2;
        else if (op.equals("*")) res = n1 * n2;
        resView.setTextSize(24);
        resView.setText(String.valueOf(res));

    }
    private void selectionnerOp(Button btnCliqué, String op) {
        operationChoisie = op;

        Button btnplus = findViewById(R.id.btnplus);
        Button btnmoins = findViewById(R.id.btnmoins);
        Button btnfois = findViewById(R.id.btnfois);
        Button btndivise = findViewById(R.id.btndivise);

        Button[] boutons = {btnplus, btnmoins, btnfois, btndivise};

        for (Button b : boutons) {
            b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.parseColor("#7491C7")));
        }

        btnCliqué.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#1C3C64")));
    }
}