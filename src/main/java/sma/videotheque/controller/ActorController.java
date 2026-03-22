package sma.videotheque.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import sma.videotheque.model.Actor;

import sma.videotheque.model.Film;
import sma.videotheque.repository.ActorRepository;
import sma.videotheque.service.ActorService;

import java.util.List;
import java.util.Optional;

@RestController
public class ActorController {
    @Autowired
    ActorService service;

    @GetMapping("/actors")
    ResponseEntity<List<Actor>> getActorsById(@RequestParam(value = "search", defaultValue = "") String search) {
        Optional<List<Actor>> actors ;
        if(search.equals("")){
            actors =  Optional.of( service.findAll());
        }
        else{
            actors = service.findActorByName(search);
        }
        if(actors.isPresent()){return ResponseEntity.ok().body(actors.get());}
        return ResponseEntity.notFound().build();

    }

    @GetMapping("/actors/{id}")
    ResponseEntity<Actor> getActorById(@PathVariable(value = "id") int id) {
        Optional<Actor> actor = service.findActorById(id);
        if (actor.isPresent()) {
            return ResponseEntity.ok().body(actor.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/actors")
    ResponseEntity<Actor> createActor(@RequestBody Actor actor) {
        return ResponseEntity.ok().body(service.insertActor(actor));
    }

    @PutMapping("actors/{id}")
    ResponseEntity<Actor> updateActor(@PathVariable(value = "id") int id, @RequestBody Actor actor) {
        Optional<Actor> actorToUpdate = service.findActorById(id);
        if (actorToUpdate.isPresent()) {
            return ResponseEntity.ok().body(service.updateActor(id, actor));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("actors/{id}")
    ResponseEntity<Actor> deleteActor(@PathVariable(value = "id") int id) {
        Optional<Actor> actorToDelete = service.findActorById(id);
        if (actorToDelete.isPresent()) {
            return ResponseEntity.ok().body(service.deleteActor(id));
        }
        return ResponseEntity.notFound().build();
    }


}
