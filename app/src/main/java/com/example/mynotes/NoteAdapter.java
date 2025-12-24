package com.example.mynotes;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.item_note, parent, false);
        }

        Note note = notes.get(position);

        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvDate = convertView.findViewById(R.id.tvDate);
        View priorityIndicator = convertView.findViewById(R.id.priorityIndicator);

        tvNom.setText(note.getNom());
        tvDate.setText(note.getDate());

        // Couleur selon la priorité
        switch (note.getPriorite()) {
            case "Haute":
                priorityIndicator.setBackgroundColor(Color.parseColor("#FF0000")); // Rouge
                break;
            case "Moyenne":
                priorityIndicator.setBackgroundColor(Color.parseColor("#FFA500")); // Orange
                break;
            case "Basse":
                priorityIndicator.setBackgroundColor(Color.parseColor("#00FF00")); // Vert
                break;
            default:
                priorityIndicator.setBackgroundColor(Color.parseColor("#CCCCCC")); // Gris
                break;
        }

        return convertView;
    }
}