import java.util.List;
import java.util.ArrayList;

public class Reporting {
    private List<FilmStudio> filmStudioList;

    public Reporting() {
        this.filmStudioList = new ArrayList<>();
    }

    public void addFilmStudio(FilmStudio filmStudio) {
        filmStudioList.add(filmStudio);
    }

    public Film longestFilmEver() {
        Film longestFilm = null;
        int longest = 0;
        for (FilmStudio studio : filmStudioList) {
            Film currentLongest = studio.getLongestFilm();
            if (currentLongest != null && currentLongest.getLength() > longest) {
                longest = currentLongest.getLength();
                longestFilm = currentLongest;
            }
        }
        return longestFilm;
    }

    public FilmStudio highestEarningStudio(int year) {
        FilmStudio highest = null;
        double max = 0;
        for (FilmStudio studio : filmStudioList) {
            double current = studio.averageEarningsByYear(year);
            if (current > max) {
                max = current;
                highest = studio;
            }
        }
        return highest;
    }

    public ArrayList<Film> totalEarningLess(double amount) {
        ArrayList<Film> totalFilms = new ArrayList<>();
        for (FilmStudio studio : filmStudioList) {
            ArrayList<Film> currentStudioFilms = (ArrayList<Film>) studio.earningLess(amount);
            totalFilms.addAll(currentStudioFilms);
        }
        return totalFilms;
    }

    public List<FilmStudio> getStudioNames() {
        return filmStudioList;
    }


}


