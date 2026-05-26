package projet.ensa.ma.roommvvm.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(Note note);

    @Delete
    void delete(Note note);

    @Query("DELETE FROM notes__table")
    void deleteAllNotes();

    @Query("SELECT * FROM notes__table ORDER BY id DESC")
    LiveData<List<Note>> getAllNotes();
}
