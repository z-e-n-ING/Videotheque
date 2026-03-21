package sma.videotheque.service;


import sma.videotheque.model.Category;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

public interface FilmService {
    Optional<Film> findById(int id);

    List<Film> findByTitle(String Title);


    Film insertFilm(Film film);

    Film updateFilm(int id, Film film);

    Film deleteActor(int id);
}
