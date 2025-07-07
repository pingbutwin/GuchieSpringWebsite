package podyakuvav;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Long id) {
        super("Duhhhh no movie with such id " + id);
    }
}
