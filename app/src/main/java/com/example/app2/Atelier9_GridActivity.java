package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier9_GridActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier9_grid);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView btn_home9grid = findViewById(R.id.btn_home9grid);
        btn_home9grid.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        String[] countries = {
                "Morocco", "France", "Spain", "Portugal", "Italy", "Germany", "UK", "USA",
                "Canada", "Brazil", "Argentina", "Mexico", "Japan", "China", "South Korea",
                "India", "Australia", "Russia", "Turkey", "Egypt", "Tunisia", "Algeria",
                "South Africa", "Nigeria", "Kenya", "Ghana", "Senegal", "Ivory Coast",
                "Mali", "Saudi Arabia", "UAE", "Qatar", "Greece", "Netherlands", "Belgium",
                "Switzerland", "Sweden", "Norway", "Thailand", "Vietnam", "Indonesia"
        };

        GridView gridView = findViewById(R.id.grid9);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                countries
        );

        gridView.setAdapter(adapter);

    }
}