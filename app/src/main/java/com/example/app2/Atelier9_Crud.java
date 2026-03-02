package com.example.app2;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Atelier9_Crud extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<Ville> maListeDeVilles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier9_crud);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView btn_homecrud = findViewById(R.id.btn_homecrud);
        btn_homecrud.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        // 1. Initialisation de la liste
        maListeDeVilles = new ArrayList<>();
        maListeDeVilles.add(new Ville("Rabat", "Description de Rabat", R.drawable.rabat));
        maListeDeVilles.add(new Ville("Casablanca", "Description de Casa", R.drawable.casa));
        maListeDeVilles.add(new Ville("Tanger", "Description de Tanger", R.drawable.tanger));

        // 2. Configuration du RecyclerView
        recyclerView = findViewById(R.id.my_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        //recyclerView.setLayoutManager(new GridLayoutManager(this, 2));


        // 3. Liaison avec l'Adapter
        MonAdapter monAdapter = new MonAdapter(maListeDeVilles);
        recyclerView.setAdapter(monAdapter);

        // On récupère le bouton d'ajout
        View btnAjouter = findViewById(R.id.btn_add);

        btnAjouter.setOnClickListener(v -> {
            // 1. Création du layout du Pop-up (comme pour l'Edit)
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(50, 40, 50, 10);

            final EditText inputNom = new EditText(this);
            inputNom.setHint("Nom de la ville (ex: Chefchaouen)");
            layout.addView(inputNom);

            final EditText inputDesc = new EditText(this);
            inputDesc.setHint("Description");
            layout.addView(inputDesc);

            // 2. Affichage de l'AlertDialog
            new AlertDialog.Builder(this)
                    .setTitle("Ajouter une nouvelle ville")
                    .setView(layout)
                    .setPositiveButton("Ajouter", (dialog, which) -> {
                        String nomSaisi = inputNom.getText().toString();
                        String descSaisie = inputDesc.getText().toString();

                        if (!nomSaisi.isEmpty()) {
                            int resID = getResources().getIdentifier(
                                    nomSaisi.toLowerCase().trim(),
                                    "drawable",
                                    getPackageName()
                            );

                            // Si l'image n'existe pas, on met une image par défaut (ex: rabat)
                            if (resID == 0) { resID = R.drawable.imagenotfound; }

                            // 4. Ajouter à la liste et informer l'Adapter
                            maListeDeVilles.add(new Ville(nomSaisi, descSaisie, resID));
                            monAdapter.notifyItemInserted(maListeDeVilles.size() - 1);

                            // Faire défiler la liste jusqu'à la nouvelle ville
                            recyclerView.scrollToPosition(maListeDeVilles.size() - 1);
                        }
                    })
                    .setNegativeButton("Annuler", null)
                    .show();
        });
    }

    // --- CLASSE MODÈLE ---
    public static class Ville {
        public String nom;
        public String description;
        public int imageId;

        public Ville(String nom, String description, int imageId) {
            this.nom = nom;
            this.description = description;
            this.imageId = imageId;
        }
        public String getNom() { return nom; }
        public String getDescription() { return description; }
        public int getImageId() { return imageId; }
    }

    // --- CLASSE ADAPTER ---
    public class MonAdapter extends RecyclerView.Adapter<MonAdapter.MyViewHolder> {
        private ArrayList<Ville> liste;
        public MonAdapter(ArrayList<Ville> liste) { this.liste = liste; }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ville, parent, false);
            return new MyViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
            Ville v = liste.get(position);
            holder.nom.setText(v.getNom());
            holder.description.setText(v.getDescription());
            holder.img.setImageResource(v.getImageId());

            // --- BOUTON SUPPRIMER ---
            holder.btnSuppr.setOnClickListener(view -> {
                int actualPos = holder.getAdapterPosition(); // Meilleure pratique
                new AlertDialog.Builder(view.getContext())
                        .setTitle("Suppression")
                        .setMessage("Es-tu sûr de vouloir supprimer " + liste.get(actualPos).getNom() + " ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            liste.remove(actualPos);
                            notifyItemRemoved(actualPos);
                            notifyItemRangeChanged(actualPos, liste.size());
                        })
                        .setNegativeButton("Non", null)
                        .show();
            });

            // --- BOUTON MODIFIER ---
            holder.btnEdit.setOnClickListener(view -> {
                int actualPos = holder.getAdapterPosition();

                LinearLayout layout = new LinearLayout(view.getContext());
                layout.setOrientation(LinearLayout.VERTICAL);
                layout.setPadding(50, 40, 50, 10);

                final EditText inputNom = new EditText(view.getContext());
                inputNom.setText(liste.get(actualPos).getNom());
                layout.addView(inputNom);

                final EditText inputDesc = new EditText(view.getContext());
                inputDesc.setText(liste.get(actualPos).getDescription());
                layout.addView(inputDesc);

                new AlertDialog.Builder(view.getContext())
                        .setTitle("Modifier la ville")
                        .setView(layout)
                        .setPositiveButton("Mettre à jour", (dialog, which) -> {
                            liste.get(actualPos).nom = inputNom.getText().toString();
                            liste.get(actualPos).description = inputDesc.getText().toString();
                            notifyItemChanged(actualPos);
                        })
                        .setNegativeButton("Annuler", null)
                        .show();
            });
        }

        @Override
        public int getItemCount() { return liste.size(); }

        public class MyViewHolder extends RecyclerView.ViewHolder {
            TextView nom, description;
            ImageView img;
            View btnEdit, btnSuppr; // "View" permet de gérer Button ou ImageButton

            public MyViewHolder(@NonNull View view) {
                super(view);
                nom = view.findViewById(R.id.txt_nom_crud);
                description = view.findViewById(R.id.txt_description_crud);
                img = view.findViewById(R.id.imageView3);
                // On s'assure que les noms correspondent à ton code et ton XML
                btnEdit = view.findViewById(R.id.btn_edit);
                btnSuppr = view.findViewById(R.id.btn_delete);
            }
        }
    }
}