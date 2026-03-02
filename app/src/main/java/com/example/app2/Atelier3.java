package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier3);

        EditText txt_nom = findViewById(R.id.txt_nom);
        EditText txt_prenom = findViewById(R.id.txt_prenom);
        EditText txt_email = findViewById(R.id.txt_email);

        ImageView btn_home3 = findViewById(R.id.btn_home3);
        Button btn_next3 = findViewById(R.id.btn_next3);

        btn_next3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = txt_nom.getText().toString();
                String s2 = txt_prenom.getText().toString();
                String s3 = txt_email.getText().toString();

                Intent intent3 = new Intent(getApplicationContext(), Atelier3_2.class);
                intent3.putExtra("c1", s1);
                intent3.putExtra("c2",s2);
                intent3.putExtra("c3",s3);

                startActivity(intent3);
            }
        });

        btn_home3.setOnClickListener(new View.OnClickListener() {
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