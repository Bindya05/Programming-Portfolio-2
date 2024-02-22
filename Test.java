/**
 * A class used to test all other classes in this [roject
 */
public class Test {
    public static void main(String[] args) {
        testFilmClass();
        testFilmStudioClass();
        testReportingClass();
        testReportingIO();
    }

    private static void testFilmClass() {
        System.out.println("Testing for the Film Class");
        // Here would be a valid Film class for all fields given
        Film film = new Film("The Demise of Danny",120,1000000,"comedy",
                2023);
        System.out.println("Film Title: "+ film.getTitle());
        System.out.println("Length: "+ film.getLength());
        System.out.println("Box Office Earnings: "+ film.getBoxOfficeEarnings());
        System.out.println("Genre: "+ film.getGenre());
        System.out.println("Year of Release: "+ film.getYearReleased());
        /*
        This would be an example of an invalid film object for all fields it will loop through the validations until a
        valid option is given, just give any valid option after it loops.
        In this part we also test the setters of the Film class
         */
        Film film1 = new Film("",-1,-1,"romance",1887);
        // Here is a test of the toString for the film object
        System.out.println(film);
    }

    private static void testFilmStudioClass() {
        System.out.println("\nTesting for the Film Class");
        FilmStudio studio = new FilmStudio("Flat33 Pictures");
        // Creating valid studio and test films
        Film film = new Film("The Demise of Danny",120,1000000,"comedy",
                2023);
        Film film1 = new Film("The Rusty's Shot",5,1500000,"horror",
                2023);
        Film film2 = new Film("The Frenchy's",365,1250000,"comedy",
                2023);
        // Gets back the empty film array of new studio
        System.out.println(studio.getFilms());
        // Add first film to the studio
        studio.addFilm(film);
        System.out.println(studio.getFilms());
        // Add second test film
        studio.addFilm(film1);
        System.out.println(studio.getFilms());
        // Add last test film
        studio.addFilm(film2);
        // Get Studio names
        System.out.println(studio.getStudioName());
        // Get the longest film the studio makes, should be "The Frenchy's"
        System.out.println("Longest Film: "+ studio.getLongestFilm().getTitle());
        // This will find the average box office earnings of the studio for a year, the result should be 1250000
        System.out.println("The average earning for 2023: "+ studio.averageEarningsByYear(2023));
        /*
         Two Tests for less than amount:
         1. Will test below 1500000 and should give the films "The Demise of Danny" and "The Frenchies"
         2. Will test below T1250000 and should give just "The Demise of Danny"
         */
        System.out.println("The films that made less than 1500000 are: "+studio.earningLess(1500000));
        System.out.println("The films that made less than 1500000 are: "+studio.earningLess(1250000));
        // toString for Film Studio
        System.out.println(studio);
    }

    private static void testReportingClass() {
        System.out.println("\nTesting for the Reporting Class");
        FilmStudio studio = new FilmStudio("Flat33 Pictures");
        FilmStudio studio1 = new FilmStudio("Girl Queen Studio's");
        // Creating valid studio and test films
        Film film = new Film("The Demise of Danny",120,1000000,"comedy",
                2023);
        Film film1 = new Film("The Rusty's Shot",5,1500000,"horror",
                2023);
        Film film2 = new Film("The Frenchy's",365,1250000,"comedy",
                2023);
        studio.addFilm(film);
        studio.addFilm(film2);
        studio1.addFilm(film1);
        // Create new reporting object
        Reporting reporting = new Reporting();
        // Print an empty film studio list
        System.out.println(reporting.getStudioNames());
        // Add the first studio
        reporting.addFilmStudio(studio);
        System.out.println(reporting.getStudioNames());
        // Add the second studio
        reporting.addFilmStudio(studio1);
        System.out.println(reporting.getStudioNames());
        // Get the highest earning studio, the result should be "Girl Queen Studio's"
        System.out.println("The highest earning studio in 2023: "+ reporting.highestEarningStudio(2023).getStudioName());
        // Get the longest film ever made, should be "The Frenchies"
        System.out.println("The longest film ever: "+ reporting.longestFilmEver().getTitle());
    }

    private static void testReportingIO() {
       System.out.println("\nTesting for the ReportingIO Class");
       System.out.println("Run ReportingIO Class");
       // Since it deals with input output it must be tested manually
    }

}
