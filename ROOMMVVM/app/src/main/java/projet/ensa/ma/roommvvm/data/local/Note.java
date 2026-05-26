package projet.ensa.ma.roommvvm.data.local;
import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "notes__table")
public class Note {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String des;


    public Note(String title, String des) {
        this.title = title;
        this.des = des;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getTitle() {
        return title;
    }


    public String getDes() {
        return des;
    }
}
