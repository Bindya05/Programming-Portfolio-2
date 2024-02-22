import java.util.Scanner;

/**
 * A Class Used to Represent a Film
 */
public class Film {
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
        this.title = title;
        this.length = length;
        this.boxOfficeEarnings = boxOfficeEarnings;
        this.yearReleased = yearReleased;
        setGenre(genre);
    }

    /**
     * Used to retrieve the title of the film
     * @return The title of the film object
     */
    public String getTitle() {
        return title;
    }

    /**
     * Used to retrieve the length in minutes of the film
     * @return The length of the film object in minutes
     */
    public int getLength() {
        return length;
    }

    /**
     * Used to retrieve the box office earnings of the film
     * @return The box office earnings of the film object
     */
    public double getBoxOfficeEarnings() {
        return boxOfficeEarnings;
    }

    /**
     * Used to retrieve the genre of the film
     * @return The genre of the film object
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Used to retrieve the year released of the film
     * @return The year released of the film object
     */
    public int getYearReleased() {
        return yearReleased;
    }

    /**
     * Allows the user to set the title of the film object
     * @param title The title of the film object
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Allows the user to set the length in minutes of the film object
     * @param length The length of the film object in minutes
     */
    public void setLength(int length) {
        this.length = length;
    }

    /**
     * Allows the user to set the box office earnings of the film object
     * @param boxOfficeEarnings The box office earnings of the film
     */
    public void setBoxOfficeEarnings(double boxOfficeEarnings) {
        this.boxOfficeEarnings = boxOfficeEarnings;
    }

    /**
     * Allows the user to set the genre of the film object
     * @param genre The genre of the film (e.g. Action, Comedy)
     */
    public void setGenre(String genre) {
        boolean valid = false;
        while (valid == false) {
            valid = validGenre(genre);
            if (valid) {
                this.genre = genre;
            } else {
                System.out.println("Invalid option must be either a comedy, action or horror movie.");
                System.out.println("Enter a genre: ");
                genre = scanner.nextLine();
            }
        }
    }

    private boolean validGenre(String genre) {
        return genre.equalsIgnoreCase("comedy") || genre.equalsIgnoreCase("horror") || genre.equalsIgnoreCase("action");
    }

    /**
     * Allows the user to set the year release of the film object
     * @param yearReleased Is the year that the movie was released
     */
    public void setYearReleased(int yearReleased) {
        this.yearReleased = yearReleased;
    }

    /**
     * A method used to represent the film object as a string
     * @return A string representation of the film object
     */
    @Override
    public String toString() {
        return "Film{" +
                "title='" + title + '\'' +
                ", length=" + length +
                ", boxOfficeEarnings=" + boxOfficeEarnings +
                ", genre='" + genre + '\'' +
                ", yearReleased=" + yearReleased +
                '}';
    }
}
