/**
 * A class used to test all other classes in this [roject
 */
public class Test {
    public static void main(String[] args) {
        testFilmClass();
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
        Film film = new Film("The Demise of Danny",120,1000000,"comedy",
                2023);
        Film film1 = new Film("The Rusty's Shot",5,1500000,"horror",
                2023);
        Film film2 = new Film("The Frenchy's",365,5,"comedy",
                2003);
    }

}
