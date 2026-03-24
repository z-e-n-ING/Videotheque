package sma.videotheque.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import sma.videotheque.model.Category;
import sma.videotheque.model.Film;
import sma.videotheque.repository.FilmRepository;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@ExtendWith(MockitoExtension.class)
public class FilmServiceTest {

    @Mock
    FilmRepository repository;

    @InjectMocks
    FilmServiceImpl service;

    @DisplayName("find film by id")
    @Test
    public void findByIdTest() {


        Long idFilm =  50L;
        Film film = new  Film() ;
        film.setId(idFilm);
        film.setDescription("test");
        film.setTitle("testTitle");
        film.setYear(2018);
        film.setCategory(new Category());

        Optional<Film> inputFilm = Optional.of(film);
        inputFilm.get().setId(idFilm);
        org.mockito.Mockito.when(repository.findById(idFilm.intValue())).thenReturn(inputFilm);

        //WHEN
        Optional<Film> outputFilm = service.findById(idFilm.intValue());
        Film artist = outputFilm.get();

        //THEN
        assertThat(artist.getId()).isEqualTo(idFilm);
        assertThat(artist.getTitle()).isEqualTo("testTitle");

    }
}
