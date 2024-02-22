// Import scanner which will be used to take users inputs to be used to navagate the class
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
        // Set a boolean variable so you can exit the menu loop preventing an infinite loop
        boolean exit = false;
        // A While loop to repeat the menu until the user chooses to exit
        while (!exit) {
            // Prints out a menu for the user to see there options and how to choose them
            System.out.println("Menu:");
            System.out.println("1. Enter Film Studio Data");
            System.out.println("2. Enter Film Data");
            System.out.println("3. Display the list of all film studios");
            System.out.println("4. List all films made by a film studio");
            System.out.println("5. Provide Reporting Statistics");
            System.out.println("6. Exit");
            System.out.println("Enter the number of your choice: ");
            // Scanner is used to take the users input and store it in the variable choice
            int choice = scanner.nextInt();
            scanner.nextLine();
            // Switch case used to run the method that the user chooses based on their input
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
                    /*
                    If choice is invalid it will say this as default and allow the user to input again once the next
                    loop happens
                     */
                    System.out.println("Invalid option");
                    break;
            }
        }
    }

    /**
     * This method will allow the studio to add a film studio to the reporting class
     */
    private static void enterStudioData() {
        // Takes in the name of the studio the user wants to add
        System.out.print("Enter film studio name: ");
        String name = scanner.nextLine();
        // Creates a new studio object with that name
        FilmStudio temp = new FilmStudio(name);
        // Adds that new studio to the reporting objects film studio list
        reporting.addFilmStudio(temp);
        // Prints out a confirmation to the user
        System.out.println("The Film Studio Has Been Added");
    }

    /**
     * This allows the user to add a film and its data to an existing film studio
     */
    private static void enterFilmData(){
        // Allows user to input a film studio name
        System.out.println("Enter film studio name: ");
        String temp = scanner.nextLine();
        FilmStudio currentStudio = findStudio(temp);
        // Checks whether it is a valid studio that exists in the reporting objects studio list
        if (currentStudio != null) {
            // If so it the user for the films data it wants to add to the film studio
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
            // Once data is collected it creates a new film object
            Film film = new Film(title, length, earnings, genre, year);
            // It adds that new film object to the chosen studios list of films
            currentStudio.addFilm(film);
            // Then Finally prints out a confirmation to the user
            System.out.println("Film data was added to the " + currentStudio + "list of films.");
        } else {
            // If the studio does not exist it will send this notification to the user
            System.out.println("Film studio was not found.");
        }
    }

    /**
     * This method will list all the films studios in the reporting object line by line
     */
    private static void allFilmStudios() {
        // A for loop that loops through the list of all film studios
        for (FilmStudio studio : reporting.getStudioNames()) {
            // Then prints each studio out line by line as the loop progresses
            System.out.println(studio.getStudioName());
        }
    }

    /**
     * This will list all the films in a specific film studio line by line
     */
    private static void filmsByFilmStudio(){
        // Asks the user to input a film studio name
        System.out.println("Enter name of the film studio: ");
        String temp = scanner.nextLine();
        FilmStudio currentStudio = findStudio(temp);
        // Checks if the film studio exist in the reporting objects film studio list
        if (currentStudio != null) {
            System.out.println("List of films by"+ currentStudio+ ":");
            // Creates a loop to loop through all the films in the given film studio objects film list
            for (Film film : currentStudio.getFilms()) {
                // Prints out the films line by line as the loop progresses
                System.out.println(film.getTitle());
            }
        } else {
            // If the studio doesn't exists it notifies the user with this method
            System.out.println("Film Studio given was not found.");
        }
    }

    /**
     * This will present the user with reporting statistics this includes displaying the film studio with the highest
     * box office earnings for a specific year, the longest film ever recorded in in the report and all films that made
     * less than a given amount
     */
    private static void reportingStatistics() {
        // Asks the user for a given yera
        System.out.println("Enter the year you want to find the highest grossing film studio for: ");
        int year = scanner.nextInt();
        // Runs the year through the reporting objects highestEarningStudio method
        FilmStudio highestEarningStudio = reporting.highestEarningStudio(year);
        // Checks if there are any studios given after running that method
        if (highestEarningStudio != null) {
            // If no studios are given it notifies the user
            System.out.println("N/A");
        } else {
            // Otherwise it displays the highest earning studio for that year to the user
            System.out.println("The Film Studio with the highest box office earnings in the year "+ year +" was: " +
                    highestEarningStudio);
        }
        // A variable is created to find the longest film ever using the reporting objects method
        Film longestFilm = reporting.longestFilmEver();
        if (longestFilm != null) {
            // If one exists it is displayed to the user with this statement
            System.out.println("The longest film ever made is: "+ longestFilm);
        } else {
            // Otherwise it shows the user there was no film that existed
            System.out.println("N/A");
        }
        // Ask the user for a given amount to find films that earned less than it
        System.out.println("This will display films earning less a given amount. Enter the amount: ");
        // Creates a variable to store that amount
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Here are the films that earn less than "+ amount +":");
        // Creates a loop to check all films that earn less than that amount on by one
        for (Film film : reporting.totalEarningLess(amount)) {
            // Prints each film that meet the criteria line by line with the name and its box office earnings
            System.out.println(film.getTitle()+" - £"+ film.getBoxOfficeEarnings());
        }
    }

    /**
     * This function is used to find a film studio in the reporting object and is used in the filmsByFilmStudio method
     * @param name Is the name of the studio the user wants to find
     * @return The studio object or null if the studio does not exist
     */
    private static FilmStudio findStudio(String name) {
        // Creates a loop to check all the studios stored in the reporting objects list
        for (FilmStudio studio : reporting.getStudioNames()) {
            // Checks whether the studio matches the name given for each studio
            if (studio.getStudioName().equalsIgnoreCase(name)) {
                // If it is found it returns the studio object to the user
                return studio;
            }
        }
        // If it is not found it returns null
        return null;
    }
}
