import java.time.LocalDate;

public class Match {
    public int id;
    private String name;
    public LocalDate date;
    public String place;

    public Match(int id, String name, LocalDate date, String place) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.place = place;
    }

}