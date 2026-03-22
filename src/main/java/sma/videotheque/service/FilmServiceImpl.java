package sma.videotheque.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sma.videotheque.model.Film;
import sma.videotheque.repository.FilmRepository;

import java.util.List;
import java.util.Optional;


@Service
public class FilmServiceImpl implements FilmService {

    @Autowired
    FilmRepository repository;

    @Override
    public Optional<Film> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Optional<List<Film>> findByTitle(String title) {
        return repository.findByTitleIgnoreCaseContaining(title);
    }

    @Override
    public List<Film> findAll() {
        return repository.findAll();
    }

    @Override
    public Film insertFilm(Film film) {
        return repository.save(film);
    }

    @Override
    public Film updateFilm(int id, Film film) {
        Optional<Film> optionalFilm = repository.findById(id);
        if (optionalFilm.isPresent()) {
            return repository.save(film);
        }
        return null;

    }

    @Override
    public Film deleteFilm(int id) {
        return null;
    }
}
