import java.util.Scanner;

public class ReportingIO {
    // Fields
    private static Reporting reporting = new Reporting();
    private static Scanner scanner = new Scanner(System.in);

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

    private static void enterStudioData() {
        System.out.print("Enter film studio name: ");
        String name = scanner.nextLine();
        FilmStudio temp = new FilmStudio(name);
        reporting.addFilmStudio(temp);
        System.out.println("The Film Studio Has Been Added");
    }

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

    private static void allFilmStudios() {
        for (FilmStudio studio : reporting.getStudioNames()) {
            System.out.println(studio.getStudioName());
        }
    }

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

    private static FilmStudio findStudio(String name) {
        for (FilmStudio studio : reporting.getStudioNames()) {
            if (studio.getStudioName().equalsIgnoreCase(name)) {
                return studio;
            }
        }
        return null;
    }
}
