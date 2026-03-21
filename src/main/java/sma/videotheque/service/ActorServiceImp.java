package sma.videotheque.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Film;
import sma.videotheque.repository.ActorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ActorServiceImp implements ActorService{

    @Autowired
    private ActorRepository repository;

    @Override
    public Optional<Actor> findActorById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Actor> findAll(String search) {
        if (! "".equals(search))
            return repository.findByNameIgnoreCaseContaining(search);
        else
            return repository.findAll();
    }

    @Override
    public List<Actor> findByFilm(Film film) {
        return List.of();
    }

    @Override
    public Actor insertActor(Actor actor) {
        return repository.save(actor);
    }

    @Override
    public Actor updateActor(int id, Actor actor) {
        Optional<Actor> oldActor =  repository.findById(id);
        if (oldActor.isPresent()) {
            return repository.save(actor);
        }
        return null;
    }

    @Override
    public Actor deleteActor(int id) {
        Optional<Actor> actor =  repository.findById(id);
        if (actor.isPresent()) {
            repository.deleteById(id);
        }
        return null;
    }
    @Override
    public List<Actor> findActorByName(String name) {
        return repository.findByNameIgnoreCaseContaining(name);
    }


}
