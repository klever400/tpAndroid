package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier9 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atelier9);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnList = findViewById(R.id.btn9_List);
        Button btnGrid = findViewById(R.id.btn9_Grid);
        Button btnSpinner = findViewById(R.id.btn9_Spinner);
        Button btnCrud = findViewById(R.id.btn9_Crud);


        btnList.setOnClickListener(v ->
                startActivity(new Intent(getApplicationContext(), Atelier9_ListActivity.class)));

        btnGrid.setOnClickListener(v ->
                startActivity(new Intent(getApplicationContext(), Atelier9_GridActivity.class)));

        btnSpinner.setOnClickListener(v ->
                startActivity(new Intent(getApplicationContext(), Atelier9_SpinnerActivity.class)));

        btnCrud.setOnClickListener(v ->
                startActivity(new Intent(getApplicationContext(), Atelier9_Crud.class)));


        ImageView btn_home9 = findViewById(R.id.btn_home9);
        btn_home9.setOnClickListener(v -> finish());
    }
}