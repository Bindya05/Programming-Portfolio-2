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

    @Override
    public String toString() {
        return "Film{" +
                "title='" + title + '\'' +
                ", length=" + length +
                ", boxOfficeEarnings=" + boxOfficeEarnings +
                ", genre='" + genre + '\'' +
                '}';
    }
}
