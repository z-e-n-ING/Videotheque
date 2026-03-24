package sma.videotheque.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.test.web.servlet.MockMvc;
import sma.videotheque.model.Film;
import sma.videotheque.service.FilmService;

import java.util.Optional;


@Tag("controllerFilm")
@WebMvcTest(controllers = FilmController.class)
public class FilmControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FilmService service;

    @DisplayName("Film list")
    @Test
    public void listFilms() throws Exception {
        mockMvc.perform(get("/films")).andExpect(status().isOk()); //test elementaire de requete get
    }

    @DisplayName("get Film with ID")
    @Test
    public void getFilmById() throws Exception {
        Film film = new Film();
        film.setId(1L);
        film.setTitle("stage : sans espoire");
        film.setDescription("je veut un stage SVP");

        when(service.findById(1)).thenReturn(Optional.of(film));

        mockMvc.perform(get("/films/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("stage : sans espoire"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("je veut un stage SVP"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }


    @DisplayName("POST Film")
    @Test
    public void createFilm() throws Exception {
        Film film = new Film();
        film.setId(1L);
        film.setTitle("stage : linkdin et le royaume du flex");
        film.setDescription("je veut un stage SVP");

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(film);

        when(service.insertFilm(isA(Film.class))).thenReturn(film);

        mockMvc.perform(post("/films")
                .contentType(MediaType.APPLICATION_JSON).content(json)
                .accept(MediaType.APPLICATION_JSON)
        )
                .andExpect(jsonPath("$").exists())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

    }

    @DisplayName("UPDATE Film")
    @Test
    public void updateFilm() throws Exception {
        Film film = new Film();
        film.setId(1L);
        film.setTitle("Assitant inge 4-6 mois en juillet ");
        film.setDescription("tres motive je peut tous faire du menage a le gestion d'infrastructure");

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(film);

        when(service.findById(1)).thenReturn(Optional.of(film));
        when(service.updateFilm(eq(1), any(Film.class))).thenReturn(film);

        mockMvc.perform(put("/films/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }



}
