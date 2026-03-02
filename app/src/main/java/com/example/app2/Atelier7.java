package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier7 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier7);

        ImageView btn_home7 = findViewById(R.id.btn_home7);
        btn_home7.setOnClickListener(v -> finish());

        ImageView img_chat = findViewById(R.id.img_chat7);
        ImageView img_baleine = findViewById(R.id.img_baleine7);
        ImageView img_chien = findViewById(R.id.img_chien7);
        ImageView img_elephant = findViewById(R.id.img_elephant7);

        View.OnClickListener animalClickListener = v -> {
            Intent intent = new Intent(getApplicationContext(), Atelier7_2.class);
            String animalChoisi = "";

            int id = v.getId();
            if (id == R.id.img_elephant7) animalChoisi = "elephant";
            else if (id == R.id.img_baleine7) animalChoisi = "baleine";
            else if (id == R.id.img_chat7) animalChoisi = "chat";
            else if (id == R.id.img_chien7) animalChoisi = "chien";

            intent.putExtra("choix_animal", animalChoisi);
            startActivity(intent);
        };

        // 3. On applique cet écouteur à chaque image
        img_elephant.setOnClickListener(animalClickListener);
        img_baleine.setOnClickListener(animalClickListener);
        img_chat.setOnClickListener(animalClickListener);
        img_chien.setOnClickListener(animalClickListener);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}