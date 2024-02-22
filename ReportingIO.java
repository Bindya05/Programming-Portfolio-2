import java.util.Scanner;


/**
 * This class is used as an interface for adding to a reporting object, this is done by displaying a menu to the user
 * taking in an input to pick which options the user wants. Each method taking inputs from the user to allow them to
 * add to the reporting object
 */
public class ReportingIO {
    // Fields
    private static Reporting reporting = new Reporting();
    private static Scanner scanner = new Scanner(System.in);

    /**
     * This is a menu that is displayed to the user so that they can choose what they want to do with the class, like
     * Enter film and film studio data, display list of film studios and films related to a specific studio and provide
     * reporting statistics
     * @param args This passes in the fields like reporting scanner, so they work in the method
     */
    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            System.out.println("Menu:");
            System.out.println("1. Enter Film Studio Data");
            System.out.println("2. Enter Film Data");
            System.out.println("3. Display the list of all film studios");
            System.out.println("4. List all films made by a film studio");
            System.out.println("5. Provide Reporting Statistics");
            System.out.println("6. Exit");
            System.out.println("Enter the number of your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    enterStudioData();
                    break;
                case 2:
                    enterFilmData();
                    break;
                case 3:
                    allFilmStudios();
                    break;
                case 4:
                    filmsByFilmStudio();
                    break;
                case 5:
                    reportingStatistics();
                    break;
                case 6:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }

    /**
     * This method will allow the studio to add a film studio to the reporting class
     */
    private static void enterStudioData() {
        System.out.print("Enter film studio name: ");
        String name = scanner.nextLine();
        FilmStudio temp = new FilmStudio(name);
        reporting.addFilmStudio(temp);
        System.out.println("The Film Studio Has Been Added");
    }

    /**
     * This allows the user to add a film and its data to an existing film studio
     */
    private static void enterFilmData(){
        System.out.println("Enter film studio name: ");
        String temp = scanner.nextLine();
        FilmStudio currentStudio = findStudio(temp);
        if (currentStudio != null) {
            System.out.println("Enter film title: ");
            String title = scanner.nextLine();
            System.out.println("Enter Length (in minutes): ");
            int length = scanner.nextInt();
            System.out.println("Enter year of release: ");
            int year = scanner.nextInt();
            System.out.println("Enter Box office Earnings for the film: ");
            double earnings = scanner.nextDouble();
            scanner.nextLine();
            System.out.println("Enter a genre, this must be either comedy, horror, or action: ");
            String genre = scanner.nextLine();
            Film film = new Film(title, length, earnings, genre, year);
            currentStudio.addFilm(film);
            System.out.println("Film data was added to the " + currentStudio + "list of films.");
        } else {
            System.out.println("Film studio was not found.");
        }
    }

    /**
     * This method will list all the films studios in the reporting object line by line
     */
    private static void allFilmStudios() {
        for (FilmStudio studio : reporting.getStudioNames()) {
            System.out.println(studio.getStudioName());
        }
    }

    /**
     * This will list all the films in a specific film studio line by line
     */
    private static void filmsByFilmStudio(){
        System.out.println("Enter name of the film studio: ");
        String temp = scanner.nextLine();
        FilmStudio currentStudio = findStudio(temp);
        if (currentStudio != null) {
            System.out.println("List of films by"+ currentStudio+ ":");
            for (Film film : currentStudio.getFilms()) {
                System.out.println(film.getTitle());
            }
        } else {
            System.out.println("Film Studio given was not found.");
        }
    }

    /**
     * This will present the user with reporting statistics this includes displaying the film studio with the highest
     * box office earnings for a specific year, the longest film ever recorded in in the report and all films that made
     * less than a given amount
     */
    private static void reportingStatistics() {
        System.out.println("Enter the year you want to find the highest grossing film studio for: ");
        int year = scanner.nextInt();
        FilmStudio highestEarningStudio = reporting.highestEarningStudio(year);
        if (highestEarningStudio != null) {
            System.out.println("N/A");
        } else {
            System.out.println("The Film Studio with the highest box office earnings in the year "+ year +" was: " +
                    highestEarningStudio);
        }
        Film longestFilm = reporting.longestFilmEver();
        if (longestFilm != null) {
            System.out.println("The longest film ever made is: "+ longestFilm);
        } else {
            System.out.println("N/A");
        }
        System.out.println("This will display films earning less a given amount. Enter the amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Here are the films that earn less than "+ amount +":");
        for (Film film : reporting.totalEarningLess(amount)) {
            System.out.println(film.getTitle()+" - £"+ film.getBoxOfficeEarnings());
        }
    }

    /**
     * This function is used to find a film studio in the reporting object and is used in the filmsByFilmStudio method
     * @param name Is the name of the studio the user wants to find
     * @return The studio object or null if the studio does not exist
     */
    private static FilmStudio findStudio(String name) {
        for (FilmStudio studio : reporting.getStudioNames()) {
            if (studio.getStudioName().equalsIgnoreCase(name)) {
                return studio;
            }
        }
        return null;
    }
}
