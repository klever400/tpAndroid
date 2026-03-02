package com.example.app2;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier5);

        ImageView imgchat = findViewById(R.id.img_chat);
        ImageView imgchien = findViewById(R.id.img_chien);
        ImageView btn_home5 = findViewById(R.id.btn_home5);

        imgchat.setOnClickListener(v -> {
            Toast.makeText(getApplicationContext(), "BONJOUR CHAT", Toast.LENGTH_SHORT).show();
            MediaPlayer mp = MediaPlayer.create(getApplicationContext(), R.raw.chat);
            mp.start();
        });

        imgchien.setOnClickListener(v -> {
            Toast.makeText(getApplicationContext(), "BONJOUR CHIEN", Toast.LENGTH_SHORT).show();
            MediaPlayer mp = MediaPlayer.create(getApplicationContext(), R.raw.chien);
            mp.start();
        });

        btn_home5.setOnClickListener(new View.OnClickListener() {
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