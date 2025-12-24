package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listViewNotes;
    private Button btnAdd;
    private ArrayList<Note> notesList;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewNotes = findViewById(R.id.listViewNotes);
        btnAdd = findViewById(R.id.btnAdd);

        // Initialiser la liste des notes
        notesList = new ArrayList<>();

        // Ajouter quelques notes de test
        notesList.add(new Note("Cours Android", "Étudier les Intents", "24/12/2024", "Haute"));
        notesList.add(new Note("Shopping", "Acheter du lait", "25/12/2024", "Basse"));

        // Configurer l'adaptateur
        adapter = new NoteAdapter(this, notesList);
        listViewNotes.setAdapter(adapter);

        // Clic sur une note pour voir les détails
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note selectedNote = notesList.get(position);
                Intent intent = new Intent(MainActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note", selectedNote);
                startActivity(intent);
            }
        });

        // Bouton pour ajouter une nouvelle note
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Note newNote = (Note) data.getSerializableExtra("newNote");
            notesList.add(newNote);
            adapter.notifyDataSetChanged();
        }
    }
}