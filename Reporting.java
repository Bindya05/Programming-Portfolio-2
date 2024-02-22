import java.util.List;
import java.util.ArrayList;

/**
 * This class stores data on Film Studio objects and the films contained within them in an array as well as being able
 * to perform tasks on those methods like adding a film studio, showing the longest film, showing the highest earning
 * film studio and films earning less than a curtain amount given by the user
 */
public class Reporting {
    //Fields
    private List<FilmStudio> filmStudioList;

    /**
     * This is the constructor method for the reporting class, it creates an array where the film studios are stored in
     */
    public Reporting() {
        this.filmStudioList = new ArrayList<>();
    }

    /**
     * This method is used to add film studios to the array created by the constructor
     * @param filmStudio Is the film studio object that we want to add to the array
     */
    public void addFilmStudio(FilmStudio filmStudio) {
        filmStudioList.add(filmStudio);
    }

    /**
     * This method is used to check all the films in every film studio and output the longest film out of them all
     * @return The longest film stored in the Reporting objects Array
     */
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

    /**
     * This will return to the user the highest earning studio on average for a specific year
     * @param year The desired year you want to find the highest earning studio on average for
     * @return The highest earning studio on average for the year given
     */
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

    /**
     * This method returns all the films in the film studio objects in the Reporting object that earn less than an
     * amount given by the user
     * @param amount Is the amount you want to display films that made less than it
     * @return Films that made less than the amount given by the user
     */
    public ArrayList<Film> totalEarningLess(double amount) {
        ArrayList<Film> totalFilms = new ArrayList<>();
        for (FilmStudio studio : filmStudioList) {
            ArrayList<Film> currentStudioFilms = (ArrayList<Film>) studio.earningLess(amount);
            totalFilms.addAll(currentStudioFilms);
        }
        return totalFilms;
    }

    /**
     * Returns the list of all the film studios in the reporting class
     * @return A list of film studios
     */
    public List<FilmStudio> getStudioNames() {
        return filmStudioList;
    }


}


