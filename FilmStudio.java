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

    public Film getLongestFilm() {
       Film longestFilm = null;
       int maxLength = 0;
       for (Film film : films) {
           if (film.getLength() > maxLength) {
               maxLength = film.getLength();
               longestFilm = film;
           }
       }
       return longestFilm;
    }

    public String averageEarningsByYear(int yearReleased) {
       int count = 0;
       double total = 0;
       for (Film film : films) {
           if (film.getYearReleased() == yearReleased) {
               total += film.getBoxOfficeEarnings();
               count++;
           }
       }
       if (count == 0) {
           return "There were no films produced this year, so earnings is 0";
       } else {
           total = total /count;
           return "The total average box office earnings for the year "+ yearReleased + "is £"+ total;

       }
    }
    
    public List<Film> EarningLess(double amount) {
       List<Film> tempList = new ArrayList<>();
       for (Film film : films) {
           if (film.getBoxOfficeEarnings() < amount) {
               tempList.add(film);
           }
       }
       return tempList;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setStudioName(String studioName) {
        this.studioName = studioName;
    }


    @Override
    public String toString() {
        return "FilmStudio{" +
                "studioName='" + studioName + '\'' +
                ", films=" + films +
                '}';
    }
}
