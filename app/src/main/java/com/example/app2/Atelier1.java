package com.example.app2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier1);

        Button btn_afficher = findViewById(R.id.btn_afficher);
        Button btn_effacer = findViewById(R.id.btn_effacer);
        ImageView btn_home1 = findViewById(R.id.btn_home1);
        TextView txt_atelier1 = findViewById(R.id.txt_atelier1);

        btn_effacer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txt_atelier1.setText("");
            }
        });
        btn_afficher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txt_atelier1.setText("Bonjour");
            }
        });
        btn_home1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}