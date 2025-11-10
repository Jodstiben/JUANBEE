package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private final List<Note> notesList;
    private final Context context;

    public NoteAdapter(List<Note> notesList, Context context) {
        this.notesList = notesList;
        this.context = context;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflates the item_note_card.xml layout
        View view = LayoutInflater.from(context).inflate(R.layout.item_note_card, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notesList.get(position);

        holder.tvTitle.setText(note.title);
        holder.tvPreview.setText(note.contentPreview);
        holder.tvDate.setText(note.date);

        // **This handles the tap action to open the note editor**
        holder.itemView.setOnClickListener(v -> {
            // NOTE: Replace 'NoteEditActivity.class' with your actual editor class
            Intent intent = new Intent(context, NoteEditActivity.class);
            // In a real app, you would pass data here: intent.putExtra("NOTE_TITLE", note.title);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return notesList.size();
    }

    // ViewHolder class to hold the view references
    public static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvPreview, tvDate;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvNoteTitle);
            tvPreview = itemView.findViewById(R.id.tvNotePreview);
            tvDate = itemView.findViewById(R.id.tvNoteDate);
        }
    }
}