package projet.ensa.ma.roommvvm.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import projet.ensa.ma.roommvvm.R;
import projet.ensa.ma.roommvvm.data.local.Note;
import projet.ensa.ma.roommvvm.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {
    private NoteViewModel noteViewModel;
    private EditText layTitle;
    private EditText Description;
    private Button bAdd;
    private Button bDeleteAll;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        layTitle = findViewById(R.id.layTitle);
        Description = findViewById(R.id.layDescription);
        bAdd = findViewById(R.id.laybtnAdd);
        bDeleteAll = findViewById(R.id.laybtnDeleteAll);

        RecyclerView recyclerView = findViewById(R.id.layrecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        adapter = new NoteAdapter();
        recyclerView.setAdapter(adapter);

        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        noteViewModel.getAllNotes().observe(this, notes -> {
            adapter.setNotes(notes);
        });

        bAdd.setOnClickListener(v -> {
            saveNote();
        });

        bDeleteAll.setOnClickListener(v -> {
            noteViewModel.deleteAllNotes();
            Toast.makeText(this, "All marks have been deleted", Toast.LENGTH_SHORT).show();
        });

        adapter.setOnItemLongClickListener(note -> {
            noteViewModel.delete(note);
            Toast.makeText(this, "Mark deleted", Toast.LENGTH_SHORT).show();
        });

        adapter.setOnItemClickListener(note -> {
            Toast.makeText(this, "Title : " + note.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }

    private void saveNote() {
        String title = layTitle.getText().toString().trim();
        String description = Description.getText().toString().trim();

        if (title.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Fill up the title and description", Toast.LENGTH_SHORT).show();
            return;
        }

        Note note = new Note(title, description);
        noteViewModel.insert(note);

        layTitle.setText("");
        Description.setText("");

        Toast.makeText(this, "Mark added", Toast.LENGTH_SHORT).show();
    }
}