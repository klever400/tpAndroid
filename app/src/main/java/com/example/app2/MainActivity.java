package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupButton(R.id.btn_atelier1, Atelier1.class);
        setupButton(R.id.btn_atelier2, Atelier2.class);
        setupButton(R.id.btn_atelier3, Atelier3.class);
        setupButton(R.id.btn_atelier4, Atelier4.class);
        setupButton(R.id.btn_atelier5, Atelier5.class);
        setupButton(R.id.btn_atelier6, Atelier6.class);
        setupButton(R.id.btn_atelier7, Atelier7.class);
        setupButton(R.id.btn_atelier8, Atelier8.class);
        setupButton(R.id.btn_atelier9, Atelier9.class);
    }

    private void setupButton(int buttonId, Class<?> targetActivity) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, targetActivity);
                startActivity(intent);
            });
        }
    }
}
