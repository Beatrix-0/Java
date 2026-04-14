package bd.edu.seu.siam.Model;

public class MySeries {
    private String name ;
    private int season;
    private int year;
    private double rating;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSeason() {
        return season;
    }

    public void setSeason(int season) {
        this.season = season;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public MySeries(){};

    public MySeries(String name, int season, int year, double rating) {
        this.name = name;
        this.season = season;
        this.year = year;
    }
}
