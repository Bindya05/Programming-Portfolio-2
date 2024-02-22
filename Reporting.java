
// Imports Array and Lists so that we can store the film studios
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
        // Creates an empty array to store the Film studios in
        this.filmStudioList = new ArrayList<>();
    }

    /**
     * This method is used to add film studios to the array created by the constructor
     * @param filmStudio Is the film studio object that we want to add to the array
     */
    public void addFilmStudio(FilmStudio filmStudio) {
        // Adds the film studio object to the filmStudioList array
        filmStudioList.add(filmStudio);
    }

    /**
     * This method is used to check all the films in every film studio and output the longest film out of them all
     * @return The longest film stored in the Reporting objects Array
     */
    public Film longestFilmEver() {
        // Creates an empty variable for the longest film, it's empty encase there is no films
        Film longestFilm = null;
        // Creates a time to compare the films to starts at 0
        int longest = 0;
        // Create for loop that checks every studio in the array
        for (FilmStudio studio : filmStudioList) {
            // Gets the longest film from that studio
            Film currentLongest = studio.getLongestFilm();
            /*
            If there is no film it will keep it null, and if the length is shorter it will not change the longest film
            stored in the variable longest
             */
            if (currentLongest != null && currentLongest.getLength() > longest) {
                // If it is longer it will change the longest film to the current film
                longest = currentLongest.getLength();
                longestFilm = currentLongest;
            }
        }
        // Return the longest film
        return longestFilm;
    }

    /**
     * This will return to the user the highest earning studio on average for a specific year
     * @param year The desired year you want to find the highest earning studio on average for
     * @return The highest earning studio on average for the year given
     */
    public FilmStudio highestEarningStudio(int year) {
        // Create an empty variable which will store a film studio, null encase there are none in the list
        FilmStudio highest = null;
        // A variable used to compare the earnings of the studios
        double max = 0;
        // A for loop that will loop through all studios in the filmStudioList
        for (FilmStudio studio : filmStudioList) {
            // Gets the average earnings of the studio and stores it
            double current = studio.averageEarningsByYear(year);
            // An if statement to check if it is the largest so far
            if (current > max) {
                // If so makes it the highest earning studio and changes the max to compare in the next loop
                max = current;
                highest = studio;
            }
        }
        // Returns the highest earning studio or null if there is no studios in the list
        return highest;
    }

    /**
     * This method returns all the films in the film studio objects in the Reporting object that earn less than an
     * amount given by the user
     * @param amount Is the amount you want to display films that made less than it
     * @return Films that made less than the amount given by the user
     */
    public ArrayList<Film> totalEarningLess(double amount) {
        // Creates a new array
        ArrayList<Film> totalFilms = new ArrayList<>();
        // Create a for loop to loop through the studio
        for (FilmStudio studio : filmStudioList) {
            // Get all films from the current studio that earn less than the given amount
            ArrayList<Film> currentStudioFilms = (ArrayList<Film>) studio.earningLess(amount);
            // Adds all the films tha meets the requirement to the totalFilms array
            totalFilms.addAll(currentStudioFilms);
        }
        // Retutns all the films under the given amount to the user in the form of an array
        return totalFilms;
    }

    /**
     * Returns the list of all the film studios in the reporting class
     * @return A list of film studios
     */
    public List<FilmStudio> getStudioNames() {
        // Returns all the film studios in the Reporting object to the user as an array
        return filmStudioList;
    }

    /**
     * Returns a string representation of the reporting object to the user
     * @return A string representation of the reporting object
     */
    @Override
    public String toString() {
        return "Reporting{" +
                "filmStudioList=" + filmStudioList +
                '}';
    }
}


