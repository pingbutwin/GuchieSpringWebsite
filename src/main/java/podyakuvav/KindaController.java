package podyakuvav;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashSet;
import java.util.List;

@Controller
public class KindaController {
    private final MovieRepository repository;
    public KindaController(MovieRepository repository) {
        this.repository = repository;
    }
    @GetMapping("/")
    public String show(Model model) {
        model.addAttribute("movies", repository.findAll());
        model.addAttribute("movie", new Movie());
        return "movies";
    }
    @GetMapping("/edit/{id}")
    public String editMovie(@PathVariable Long id, Model model) {
        model.addAttribute("movies", repository.findAll());
        model.addAttribute("movie", repository.findById(id).orElse(new Movie()));
        return "movies";
    }

    @PostMapping("/add")
    public String addMovie( @ModelAttribute Movie movie, Model model) {
        if (repository.findByNameAndAuthorAndBirthYear(
                movie.getName(), movie.getAuthor(), movie.getBirthYear()
        ).isEmpty()) {
            repository.save(movie);

        }
        return "redirect:/";
    }

    @PutMapping("/update/{id}")
    public String updateMovie(@PathVariable Long id, @ModelAttribute Movie movie) {
        movie.setId(id);
        repository.save(movie);
        return "redirect:/";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        Movie temp = repository.findById(id).get();
        repository.deletedMovies.add(temp);
        repository.delete(temp);
        return "redirect:/";
    }
}
