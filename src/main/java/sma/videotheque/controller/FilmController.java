package sma.videotheque.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;

import sma.videotheque.service.FilmService;

import java.util.List;
import java.util.Optional;

@RestController

public class FilmController {
    @Autowired
    FilmService service;

    @GetMapping("/films")
    ResponseEntity<List<Film>> getCategories(@RequestParam(value = "search", defaultValue = "") String search) {
        Optional<List<Film>> films;
        if (search.equals("")) {
            films = Optional.of(service.findAll());
        } else {
            films = service.findByTitle(search);
        }
        if (films.isPresent()) {
            return ResponseEntity.ok().body(films.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/films/{id}")
    ResponseEntity<Film> getFilmById(@PathVariable(value = "id") int id) {
        Optional<Film> films = service.findById(id);
        if (films.isPresent()) {
            return ResponseEntity.ok().body(films.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/films/{id}/actors") // find all acotrs of a film
    ResponseEntity<List<Actor>> getActorsByFilmId(@PathVariable(value = "id") int id) {
        Optional<Film> film = service.findById(id);
        if (film.isPresent()) {
            return ResponseEntity.ok().body(film.get().getActors());
        }
        return ResponseEntity.notFound().build();
    }




    @PutMapping("/films/{id}")
    ResponseEntity<Film> updateFilm(@PathVariable(value = "id") int id, @RequestBody Film category) {
        Optional<Film> oldCategories = service.findById(id);
        if (oldCategories.isPresent()) {
            return ResponseEntity.ok().body(service.updateFilm(id, category));
        }
        return ResponseEntity.notFound().build();
    }


    @PostMapping("/films")
    ResponseEntity<Film> addFilm(@RequestBody Film category) {
        return ResponseEntity.ok().body(service.insertFilm(category));
    }

    @DeleteMapping("films")
    ResponseEntity<Film> deleteFilm(@RequestParam(value = "id") int id) {
        return ResponseEntity.ok().body(service.deleteFilm(id));
    }

}
