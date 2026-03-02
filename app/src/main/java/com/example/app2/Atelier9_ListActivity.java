package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier9_ListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atelier9_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView btn_home9list = findViewById(R.id.btn_home9list);
        btn_home9list.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        ListView list9 = findViewById(R.id.list9);

        String[] countries = {
                "Morocco", "France", "Spain", "Portugal", "Italy", "Germany", "UK",
                "USA", "Canada", "Brazil", "Argentina", "Mexico", "Japan", "China",
                "South Korea", "India", "Australia", "Russia", "Turkey", "Egypt",
                "Tunisia", "Algeria", "South Africa", "Nigeria", "Kenya", "Ghana",
                "Senegal", "Ivory Coast", "Mali", "Saudi Arabia", "UAE", "Qatar",
                "Greece", "Netherlands", "Belgium", "Switzerland", "Sweden", "Norway",
                "Thailand", "Vietnam", "Indonesia", "Malaysia", "New Zealand", "Chile",
                "Colombia", "Peru", "Cuba", "Jamaica", "Poland", "Ukraine"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, countries);

        list9.setAdapter(adapter);

        list9.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, countries[position], Toast.LENGTH_SHORT).show());
    }
}