package sma.videotheque.repository;

import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

public interface FilmRepository extends JpaRepository<Film, Integer> {
    Optional<List<Film>> findByTitleIgnoreCaseContaining(String title);


}
