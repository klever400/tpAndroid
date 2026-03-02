package com.example.app2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.MediaController;

import java.util.Map;


public class Atelier7_2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier72);

        ImageView btn_home72 = findViewById(R.id.btn_home72);
        btn_home72.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });


        Button btn_retour_72 = findViewById(R.id.btn_retour_72);
        btn_retour_72.setOnClickListener(v -> finish());

        VideoView maVideo = findViewById(R.id.maVideo);
        TextView maDesc = findViewById(R.id.maDesc);

        String animalRecu = getIntent().getStringExtra("choix_animal");

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(maVideo);
        maVideo.setMediaController(mediaController);

        Map<String, String> desc = Map.of(
                "chat", "Petit félin indépendant et mystérieux, le chat séduit par son agilité et ses sens hyper-développés.\n" + "\n" + "Compagnon apaisant, son ronronnement est reconnu pour réduire le stress. Animal propre et curieux, il apporte une présence gracieuse et unique à chaque foyer.",
                "elephant", "Géant terrestre à l'intelligence exceptionnelle, l'éléphant est célèbre pour sa mémoire légendaire et sa structure sociale complexe.\n" + "\n" + "Sa trompe est un outil polyvalent indispensable à sa survie. Véritable ingénieur de la nature, il est un pilier crucial de la biodiversité.",
                "chien", "Fidèle compagnon depuis des millénaires, le chien se distingue par sa loyauté inconditionnelle et sa capacité à comprendre nos émotions.\n" + "\n" + "Qu'il soit protecteur ou simple ami, il enrichit notre quotidien par sa sensibilité et son besoin viscéral d'interaction.",
                "baleine", "Colosse des océans, la baleine incarne la puissance et la sérénité des profondeurs.\n" + "\n" + "Pilier de l'écosystème marin, elle parcourt les mers en communiquant par des chants mélodiques. Sa protection est vitale pour l'équilibre de nos océans et la production d'oxygène."
        );


        maVideo.setOnPreparedListener(mp -> {
            mediaController.setAnchorView(maVideo);
        });

        maDesc.setText(desc.get(animalRecu));

        int videoResId = getResources().getIdentifier(animalRecu, "raw", getPackageName());

        if (videoResId != 0) {
            maVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + videoResId));
            maVideo.start();
        }

        maVideo.start();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}