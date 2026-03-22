package sma.videotheque.service;


import sma.videotheque.model.Actor;
import sma.videotheque.model.Category;
import sma.videotheque.model.Film;

import java.util.List;
import java.util.Optional;

public interface ActorService {
    Optional<List<Actor>> findActorByName(String name);

    Optional<Actor> findActorById(int id);

    List<Actor> findAll();//search shall be handeled by the controller


    Actor insertActor(Actor actor);
    Actor updateActor(int id,Actor actor);
    Actor deleteActor(int id);

}
