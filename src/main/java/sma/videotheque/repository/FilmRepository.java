package sma.videotheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {
    List<Film> findByTitleIgnoreCaseContaining(String title);


}
