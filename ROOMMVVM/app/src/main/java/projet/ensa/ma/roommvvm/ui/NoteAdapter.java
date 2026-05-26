package projet.ensa.ma.roommvvm.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import projet.ensa.ma.roommvvm.R;
import projet.ensa.ma.roommvvm.data.local.Note;
import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteHolder> {
    private List<Note> notes = new ArrayList<>();
    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;

    public interface OnItemClickListener {
        void onItemClick(Note note);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Note note);
    }


    public void setNotes(List<Note> notes) {
        this.notes = notes;
        notifyDataSetChanged();
    }



    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }



    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }



    @NonNull
    @Override
    public NoteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.note_item, parent, false);
        return new NoteHolder(itemView);
    }



    @Override
    public void onBindViewHolder(@NonNull NoteHolder holder, int position) {
        Note currentNote = notes.get(position);
        holder.Title.setText(currentNote.getTitle());
        holder.Description.setText(currentNote.getDes());
    }


    @Override
    public int getItemCount() {
        return notes.size();
    }


    class NoteHolder extends RecyclerView.ViewHolder {
        private final TextView Title;

        private final TextView Description;

        public NoteHolder(@NonNull View itemView) {
            super(itemView);


            Title = itemView.findViewById(R.id.Title);
            Description = itemView.findViewById(R.id.Description);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (clickListener != null && position != RecyclerView.NO_POSITION) {
                    clickListener.onItemClick(notes.get(position));
                }
            });


            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (longClickListener != null && position != RecyclerView.NO_POSITION) {
                    longClickListener.onItemLongClick(notes.get(position));
                    return true;
                }
                return false;
            });
        }
    }
}
