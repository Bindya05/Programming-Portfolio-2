// Imports Arrays and Lists in order to store films in the film studio objects
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Represents a film studio that produces films
 */
public class FilmStudio  {
    // Fields
    private String studioName;
    private List<Film> films;
    private Scanner scanner;

    /**
     * This will construct a Film Studio object with a given name and create an empty list of films
     * @param studioName The name of the film studio given by the user
     */
    // Constructor
   public FilmStudio(String studioName) {
       // Runs a separate method, used to validate name length
       setStudioName(studioName);
       this.films = new ArrayList<>();
   }

    /**
     * Used to get the name of the film studio and return it to the user
     * @return The film studio name of the film studio object
     */
   public String getStudioName() {
       // Returns the film studio objects name to the user or function
       return studioName;
   }

    /**
     * Will allow the user to add a film to the film array in the film studio object
     * @param film Is a film object created using film class
     */
   public void addFilm(Film film) {
       // Add the film provided through the parameters to the films array
       films.add(film);
   }

   public Film getLongestFilm() {
       // Creates a null variable for the longest film encase there are no films in  the FilmStudio object
       Film longestFilm = null;
       // Makes the longest length 0 to start with encase there are no films and to compare to other films
       int maxLength = 0;
       // Create for loop to cycle through all the films in the list
       for (Film film : films) {
           if (film.getLength() > maxLength) {
               maxLength = film.getLength();
               longestFilm = film;
           }
       }
       return longestFilm;
   }

    /**
     * Used to output the average earnings of a film studio for a given year
     * @param yearReleased The year that the user wants to know the average earnings made by the film studio
     * @return A string naming the year and the average earnings calculated
     */
   public double averageEarningsByYear(int yearReleased) {
       int count = 0;
       double total = 0;
       for (Film film : films) {
           if (film.getYearReleased() == yearReleased) {
               total += film.getBoxOfficeEarnings();
               count++;
           }
       }
       if (count == 0) {
           return 0;
       } else {
           total = total /count;
           return total;

       }
   }

    /**
     * Checks how many films produced by the film studio earn less than a given amount
     * @param amount The amount given by the user to check what films made less than that amount in box office earnings
     * @return A List of films that earned less than the given amount
     */
   public List<Film> earningLess(double amount) {
       List<Film> tempList = new ArrayList<>();
       for (Film film : films) {
           if (film.getBoxOfficeEarnings() < amount) {
               tempList.add(film);
           }
       }
       return tempList;
   }
    /**
     * Returns the list of films made by the film studio
     * @return List of films
     */
   public List<Film> getFilms() {
        return films;
   }

    /**
     * Allows the user to set the film studio's name
     * @param studioName The name the user wants to set the film studio to
     */

   public void setStudioName(String studioName) {
       // Create a variable so that the next while will end when the title length is valid
       boolean valid = false;
       // Loops till valid option is given
       while (!valid) {
           // Checks if title string is empty
           if (!(studioName).isEmpty()) {
               // If not it sets the title to the one provided
               this.studioName = studioName;
               // Exits the loop
               valid = true;
           } else {
               // If it is empty it tells the user it is an invalid option and lets them enter it again
               System.out.println("Invalid option the title cant be empty");
               System.out.println("Enter the title of the film: ");
               studioName = scanner.nextLine();
           }
       }
   }

    /**
     * Returns a string representation of the film studio object to the user
     * @return A string representation of the film studio object
     */
    @Override
    public String toString() {
        return "FilmStudio{" +
                "studioName='" + studioName + '\'' +
                ", films=" + films +
                '}';
    }
}
