public class Film {
    private String title;
    private int length;
    private double boxOfficeEarnings;
    private String genre;

    // Constructor
    public Film(String title, int length, double boxOfficeEarnings, String genre) {
        this.title = title;
        this.length = length;
        this.boxOfficeEarnings = boxOfficeEarnings;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    public double getBoxOfficeEarnings() {
        return boxOfficeEarnings;
    }

    public String getGenre() {
        return genre;
    }



}
