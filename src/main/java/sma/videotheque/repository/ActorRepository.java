package sma.videotheque.repository;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

public interface ActorRepository extends JpaRepository<Actor, Integer> {

    Optional<List<Actor>> findByNameIgnoreCaseContaining(String name);

    Optional<Actor> findByFilmsId(int  filmsId);
}
