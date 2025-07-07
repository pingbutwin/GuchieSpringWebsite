package podyakuvav;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class LoadDB {
    private static final Logger log = LoggerFactory.getLogger(LoadDB.class);

    @Bean
    CommandLineRunner initDatabase(MovieRepository repository) {

        return args -> {
            potentialAdding(
                    repository, "Naked Muscle 3", "ProMuscle Media",
                    1998, Rating.COOL_AF);
            potentialAdding(
                    repository, "9½ Inches", "Thor Productions",
                    1998, Rating.COOL_AF);
            potentialAdding(
                    repository, "Billy Herrington's Body Shop", "All Worlds Video",
                    1999, Rating.COOL_AF);
            potentialAdding(
                    repository, "The Great Gatsby", "Baz Luhrmann",
                    2013, Rating.MID);
            potentialAdding(
                    repository, "The Green Mile", "Frank Darabont",
                    1999, Rating.MID);
        };
    }
    private void potentialAdding(
            MovieRepository repository, String name, String author, int birthYear, Rating rate
    ) {
        if (repository.findByNameAndAuthorAndBirthYear(name, author, birthYear).isEmpty()) {
            Movie movie = new Movie(name, author, birthYear, rate);
            if(repository.deletedMovies.contains(movie)) {
                repository.save(movie);
                log.info("Preloaded: " + movie);
            }
        } else {
            log.info("Movie already exists: " + name + " by " + author);
        }
    }
}
