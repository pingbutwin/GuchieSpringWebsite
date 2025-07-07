package podyakuvav;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findByNameAndAuthorAndBirthYear(String name, String author, int year);
    LinkedHashSet<Movie> deletedMovies = new LinkedHashSet<>();

}
