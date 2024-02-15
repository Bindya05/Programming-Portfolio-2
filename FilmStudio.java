import java.util.ArrayList;
import java.util.List;

public class FilmStudio  {
    private String studioName;
    private List<Film> films;

   public FilmStudio(String studioName) {
       this.studioName = studioName;
       this.films = new ArrayList<>();
   }

   public String getStudioName() {
       return studioName;
   }


   public void addFilm(Film film) {
       films.add(film);
   }



}
