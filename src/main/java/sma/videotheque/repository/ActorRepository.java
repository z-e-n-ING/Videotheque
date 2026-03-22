package sma.videotheque.repository;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;

import java.util.List;

public interface ActorRepository extends JpaRepository<Actor, Integer> {

    List<Actor> findByNameIgnoreCaseContaining(String name);

    List<Actor> findByFilmsId(int  filmsId);
}
