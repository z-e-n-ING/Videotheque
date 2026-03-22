package sma.videotheque.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import sma.videotheque.model.Actor;

import sma.videotheque.repository.ActorRepository;
import sma.videotheque.service.ActorService;

import java.util.List;
import java.util.Optional;

@Controller
public class ActorController {
    @Autowired
    ActorService service;

    @GetMapping("/actors")
    ResponseEntity<List<Actor>> getActorsById(@RequestParam(value = "search",defaultValue = "") String search) {
        List <Actor> actors;
        try{
            actors = service.findAll(search);
        }
        catch (Exception e){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body( actors);

    }


}
