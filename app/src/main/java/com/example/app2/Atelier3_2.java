package com.example.app2;

import android.content.Intent;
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

public class Atelier3_2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier32);
        
        ImageView btn_home32 = findViewById(R.id.btn_home32);
        Button btn_retour32= findViewById(R.id.btn_retour32);

        Intent intent3 = getIntent();
        String c1 = intent3.getStringExtra("c1");
        String c2 = intent3.getStringExtra("c2");
        String c3 = intent3.getStringExtra("c3");

        TextView t1 = findViewById(R.id.txt_bonjour32);
        TextView t2 = findViewById(R.id.txt_email32);

        t1.setText("Bonjour  "+c1+" "+c2);
        t2.setText("Votre email est : "+c3);

        btn_home32.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent32 = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent32);
            }
        });

        btn_retour32.setOnClickListener(new View.OnClickListener() {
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
