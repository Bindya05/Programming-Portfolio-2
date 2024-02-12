public class Film {
    private String title;
    private int length;
    private double boxOfficeEarnings;
    private String genre;

    private int yearReleased;

    // Constructor
    public Film(String title, int length, double boxOfficeEarnings, String genre, int yearReleased) {
        this.title = title;
        this.length = length;
        this.boxOfficeEarnings = boxOfficeEarnings;
        this.genre = genre;
        this.yearReleased = yearReleased;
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

    public int getYearReleased() {
        return yearReleased;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public void setBoxOfficeEarnings(double boxOfficeEarnings) {
        this.boxOfficeEarnings = boxOfficeEarnings;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setYearReleased(int yearReleased) {
        this.yearReleased = yearReleased;
    }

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
