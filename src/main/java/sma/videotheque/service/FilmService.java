package sma.videotheque.service;


import sma.videotheque.model.Category;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

public interface FilmService {
    Optional<Film> findById(int id);

    Optional<List<Film>>findByTitle(String title);

    List<Film> findAll();
    Film insertFilm(Film film);

    Film updateFilm(int id, Film film);

    Film deleteFilm(int id);
}
