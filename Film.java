// Import scanner which will be used to take user inputs
import java.util.Scanner;

/**
 * A Class Used to Represent a Film
 */
public class Film {
    //Fields
    private String title;
    private int length;
    private double boxOfficeEarnings;
    private String genre;
    private int yearReleased;
    private static Scanner scanner = new Scanner(System.in);


    /**
     * The constructor used to make a film object with the following attributes
     * @param title The title of the film
     * @param length The length of the film in minutes
     * @param boxOfficeEarnings The box office earnings of the film
     * @param genre The genre of the film (e.g. Action, Comedy)
     * @param yearReleased The year the film was released
     */
    public Film(String title, int length, double boxOfficeEarnings, String genre, int yearReleased) {
        // Sets all the fields provided to the film object
        // Runs a separate method, this validates that the string isn't empty
        setTitle(title);
        // Runs a separate method, this validates that the length > 0
        setLength(length);
        // Runs a separate method, this checks the value entered is positive
        setBoxOfficeEarnings(boxOfficeEarnings);
        /*
        Runs a separate method, this is to check the film was made after 1888 which was when the first
        film ever made was
         */
        setYearReleased(yearReleased);
        // Runs a separate method, this is to validate the options provide for genre
        setGenre(genre);
    }

    /**
     * Used to retrieve the title of the film
     * @return The title of the film object
     */
    public String getTitle() {
        // Returns the title of a film object to the user
        return title;
    }

    /**
     * Used to retrieve the length in minutes of the film
     * @return The length of the film object in minutes
     */
    public int getLength() {
        // Returns the length in minutes of a film object to the user
        return length;
    }

    /**
     * Used to retrieve the box office earnings of the film
     * @return The box office earnings of the film object
     */
    public double getBoxOfficeEarnings() {
        // Returns the box office earnings of a film object to the user
        return boxOfficeEarnings;
    }

    /**
     * Used to retrieve the genre of the film
     * @return The genre of the film object
     */
    public String getGenre() {
        // Returns the genre of a film object to the user
        return genre;
    }

    /**
     * Used to retrieve the year released of the film
     * @return The year released of the film object
     */
    public int getYearReleased() {
        // Returns the year released of a film object to the user
        return yearReleased;
    }

    /**
     * Allows the user to set the title of the film object
     * @param title The title of the film object
     */
    public void setTitle(String title) {
        // Create a variable so that the next while will end when the title length is valid
        boolean valid = false;
        // Loops till valid option is given
        while (!valid) {
            // Checks if title string is empty
            if (!(title).isEmpty()) {
                // If not it sets the title to the one provided
                this.title = title;
                // Exits the loop
                valid = true;
            } else {
                // If it is empty it tells the user it is an invalid option and lets them enter it again
                System.out.println("Invalid option the title cant be empty");
                System.out.println("Enter the title of the film: ");
                length = scanner.nextInt();
            }
        }
    }



    /**
     * Allows the user to set the length in minutes of the film object
     * @param length The length of the film object in minutes
     */
    public void setLength(int length) {
        // Create a variable so that the next while will end when the length is valid
        boolean valid = false;
        // Loops till valid option is given
        while (!valid) {
            // Checks if length is greater than 0
            if (length > 0 ) {
                // If so then it set the length to the length provided
                this.length = length;
                // Exits the loop
                valid = true;
            } else {
                // If not tells the user it is an invalid option and lets them enter it again
                System.out.println("Invalid option must positive");
                System.out.println("Enter the length in minutes: ");
                length = scanner.nextInt();
            }
        }
    }

    /**
     * Allows the user to set the box office earnings of the film object
     * @param boxOfficeEarnings The box office earnings of the film
     */
    public void setBoxOfficeEarnings(double boxOfficeEarnings) {
        // Create a variable so that the next while will end when the box office earning is valid
        boolean valid = false;
        // Loops till valid option is given
        while (!valid) {
            if (boxOfficeEarnings >= 0) {
                // If so then it set the box office earnings to the one provided
                this.boxOfficeEarnings = boxOfficeEarnings;
                valid = true;
            } else {
                // If not it tells the user it is an invalid option and lets them enter it again
                System.out.println("Invalid option must be a positive integer.");
                System.out.println("Enter the box office earnings of the film: ");
                boxOfficeEarnings = scanner.nextDouble();
            }
        }




    }

    /**
     * Allows the user to set the genre of the film object
     * @param genre The genre of the film (e.g. Action, Comedy)
     */
    public void setGenre(String genre) {
        // Create a variable so that the next while will end when the genre is valid
        boolean valid = false;
        // Create a while loop to check validity of the fil genre and will not stop till it is valid
        while (valid == false) {
            // Use another method (validGenre) to check if the genre provided is valid
            valid = validGenre(genre);
            if (valid) {
                // If valid it sets the genre to the one given
                this.genre = genre;
            } else {
                // If invalid it tells the user the valid options and asks them to submit it again
                System.out.println("Invalid option must be either a comedy, action or horror movie.");
                System.out.println("Enter a genre: ");
                genre = scanner.nextLine();
            }
        }
    }

    /**
     * This Method checks if the genre provided is a valid genre out of the three options (comedy, action, horror)
     * @param genre The genre provided by the user
     * @return Returns a boolean value to indicate if it is a valid genre
     */
    private boolean validGenre(String genre) {
        // Returns a boolean value for if the genre provided by the user is valid
        return genre.equalsIgnoreCase("comedy") || genre.equalsIgnoreCase("horror") ||
                genre.equalsIgnoreCase("action");
    }

    /**
     * Allows the user to set the year release of the film object
     * @param yearReleased Is the year that the movie was released
     */
    public void setYearReleased(int yearReleased) {
        // Create a variable so that the next while will end when the year is valid
        boolean valid = false;
        while (!valid) {
            // Checks if the year provided is valid (greater than 1888 because that's when the first fil was created)
            if (yearReleased >= 1888) {
                // If so then it set the year to the year provided
                this.yearReleased = yearReleased;
                valid = true;
            } else {
                // If not it tells the user it is an invalid option and lets them enter it again
                System.out.println("Invalid option over the year 1888, this was when the first ever film was made.");
                System.out.println("Enter the year the film was made: ");
                yearReleased = scanner.nextInt();
            }
        }

    }

    /**
     * A method used to represent the film object as a string
     * @return A string representation of the film object
     */
    @Override
    public String toString() {
        // Returns the sting form of a film object
        return "Film{" +
                "title='" + title + '\'' +
                ", length=" + length +
                ", boxOfficeEarnings=" + boxOfficeEarnings +
                ", genre='" + genre + '\'' +
                ", yearReleased=" + yearReleased +
                '}';
    }
}
