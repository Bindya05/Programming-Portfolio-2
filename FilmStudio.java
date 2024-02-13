import java.util.ArrayList;
import java.util.List;

public class FilmStudio  {
    private String name;
    private List<Film> films;

   public FilmStudio(String name) {
       this.name = name;
       this.films = new ArrayList<>();
   }

   public void addFilm(Film film) {
       films.add(film);
   }



}
