package podyakuvav;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.Date;
import java.util.Objects;

@Entity
public class Movie {
    private @Id
    @GeneratedValue Long id;
    private String name;
    private String author;
    private int birthYear;
    private Rating rate;
    public Movie() {}

    public Movie(String name, String author,
                 int birthYear, Rating rate) {

        this.id = id;
        this.name = name;
        this.author = author;
        this.birthYear = birthYear;
        this.rate = rate;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getAuthor() {
        return author;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public Rating getRate() {
        return rate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public void setRate(Rating rate) {
        this.rate = rate;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;
        if (!(o instanceof Movie))
            return false;
        Movie movie = (Movie) o;
        return Objects.equals(this.name, movie.name)
                && Objects.equals(this.author, movie.author)
                && Objects.equals(this.birthYear, movie.birthYear)
                && Objects.equals(this.rate, movie.rate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.author, this.birthYear, this.rate);
    }

    @Override
    public String toString() {
        return "Movie{" + "id=" + this.id + ", name='" + this.name
                + '\'' + ", author='" + this.author + '\'' +
                '\'' + ", year='" + this.birthYear + '\'' +
                '\'' + ", rate='" + this.rate + '\'' + '}';
    }
}
