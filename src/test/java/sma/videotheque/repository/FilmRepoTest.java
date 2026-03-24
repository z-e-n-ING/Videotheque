package sma.videotheque.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import sma.videotheque.model.Actor;
import sma.videotheque.model.Category;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class FilmRepoTest {

    @Autowired
    private ActorRepository actorRepository;


    @Autowired
    private FilmRepository filmRepository;

    private Actor actor1;
    private Actor actor2;

    @BeforeEach
    void setUp() {
        filmRepository.deleteAll();
        actorRepository.deleteAll();

        actor1 = new Actor();
        actor1.setName("Leonardo DiCaprio");
        actor1.setBio("American actor");
        actorRepository.save(actor1);

        actor2 = new Actor();
        actor2.setName("Christian Bale");
        actor2.setBio("British actor");
        actorRepository.save(actor2);
    }

    @DisplayName("Find actor by name containing")
    @Test
    void findByNameIgnoreCaseContaining_found() {
        Optional<List<Actor>> result = actorRepository.findByNameIgnoreCaseContaining("leo");
        assertThat(result).isPresent();
        assertThat(result.get()).hasSize(1);
        assertThat(result.get().get(0).getName()).isEqualTo("Leonardo DiCaprio");
    }

    @DisplayName("Find actor by name containing -case")
    @Test
    void findByNameIgnoreCaseContaining_caseInsensitive() {
        Optional<List<Actor>> result = actorRepository.findByNameIgnoreCaseContaining("CHRISTIAN");
        assertThat(result).isPresent();
        assertThat(result.get().get(0).getName()).isEqualTo("Christian Bale");
    }

    @DisplayName("Find actor by (unvalid) name containing ")
    @Test
    void findByNameIgnoreCaseContaining_notFound() {
        Optional<List<Actor>> result = actorRepository.findByNameIgnoreCaseContaining("unknown");
        assertThat(result.get()).isEmpty();
    }

    @Autowired
    private CategoryRepository categoryRepository;


    @Test
    void findByFilmsId_found() {
        // create a category first
        Category category = new Category();
        category.setName("Action");
        categoryRepository.save(category);


        Film film = new Film();
        film.setTitle("Inception");
        film.setDuration(148);
        film.setCategory(category);
        film.setActors(List.of(actor1));
        filmRepository.save(film);

        Optional<Actor> result = actorRepository.findByFilmsId(film.getId().intValue());
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Leonardo DiCaprio");
    }

    @DisplayName("Find actor by film (unvalid) id ")
    @Test
    void findByFilmsId_notFound() {
        Optional<Actor> result = actorRepository.findByFilmsId(999);
        assertThat(result).isEmpty();
    }
}