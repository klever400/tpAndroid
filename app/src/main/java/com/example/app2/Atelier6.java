package com.example.app2;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier6);

        ImageView btn_home6 = findViewById(R.id.btn_home6);

        btn_home6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        int[] imgIds = {R.id.img_c0, R.id.img_c1, R.id.img_c2, R.id.img_c3, R.id.img_c4,
                R.id.img_c5, R.id.img_c6, R.id.img_c7, R.id.img_c8, R.id.img_c9};

        for (int i = 1; i < imgIds.length; i++) {
            int index = i;
            ImageView img = findViewById(imgIds[i]);

            img.setOnClickListener(v -> {
                String audioName = "a" + index;
                int resId = getResources().getIdentifier(audioName, "raw", getPackageName());
                MediaPlayer mp = MediaPlayer.create(getApplicationContext(), resId);
                mp.start();
            });
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}