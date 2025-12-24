package com.example.mynotes;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView tvDetailNom, tvDetailDescription, tvDetailDate, tvDetailPriorite;
    private ImageView ivPhoto;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        tvDetailNom = findViewById(R.id.tvDetailNom);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        tvDetailDate = findViewById(R.id.tvDetailDate);
        tvDetailPriorite = findViewById(R.id.tvDetailPriorite);
        ivPhoto = findViewById(R.id.ivPhoto);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer la note passée en paramètre
        Note note = (Note) getIntent().getSerializableExtra("note");

        if (note != null) {
            tvDetailNom.setText(note.getNom());
            tvDetailDescription.setText(note.getDescription());
            tvDetailDate.setText(note.getDate());
            tvDetailPriorite.setText(note.getPriorite());

            // Afficher la photo si elle existe
            if (note.getPhotoPath() != null && !note.getPhotoPath().isEmpty()) {
                Bitmap bitmap = BitmapFactory.decodeFile(note.getPhotoPath());
                ivPhoto.setImageBitmap(bitmap);
                ivPhoto.setVisibility(View.VISIBLE);
            }
        }

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}