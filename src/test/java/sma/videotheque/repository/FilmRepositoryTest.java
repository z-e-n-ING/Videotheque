package sma.videotheque.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import sma.videotheque.model.Film;
import sma.videotheque.repository.FilmRepository;

@Tag("repositoryFilm")
@WebMvcTest(controllers = FilmRepository.class)

public class FilmRepositoryTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private FilmRepository filmRepository;

    @DisplayName("")
    @Test
    public void findAll() throws Exception {
        Film film = new Film();
    }

}
