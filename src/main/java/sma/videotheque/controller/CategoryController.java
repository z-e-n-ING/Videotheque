package sma.videotheque.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sma.videotheque.model.Category;

import sma.videotheque.model.Film;
import sma.videotheque.service.CategoryService;

import java.util.List;
import java.util.Optional;

@RestController

public class CategoryController {
    @Autowired
    CategoryService service;

    @GetMapping("/categories")
    ResponseEntity<List<Category>> getCategories(@RequestParam(value = "search", defaultValue = "") String search) {
        Optional<List<Category>> categories;
        if (search.equals("")) {
            categories = Optional.of(service.findAll());
        } else {
            categories = service.findByName(search);
        }
        if (categories.isPresent()) {
            return ResponseEntity.ok().body(categories.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/categories/{id}")
    ResponseEntity<Category> getCategoryById(@PathVariable(value = "id") int id) {
        Optional<Category> categories = service.findById(id);
        if (categories.isPresent()) {
            return ResponseEntity.ok().body(categories.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/categories/{id}/films")
    ResponseEntity <List<Film>> getFilmsByCategorieId(@PathVariable(value = "id") int id) {
        Optional<Category> categories = service.findById(id);
        if (categories.isPresent()) {
            return ResponseEntity.ok().body(categories.get().getFilms());
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/categories/{name}/films")
    ResponseEntity <List<Film>> getFilmsByCategorieId(@PathVariable(value = "name")  String name) {
        Optional<List<Category>> categories = service.findByName(name);

        if (categories.isPresent() && categories.get().size() == 1) {
            Category category = categories.get().get(0);
            return ResponseEntity.ok().body(category.getFilms());
        } else if (categories.get().size() >1) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.notFound().build();
    }


    @PutMapping("/categories/{id}")
    ResponseEntity<Category> updateCategory(@PathVariable(value = "id") int id, @RequestBody Category category) {
        Optional<Category> oldCategories = service.findById(id);
        if (oldCategories.isPresent()) {
            return ResponseEntity.ok().body(service.updateCategory(id, category));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/categories")
    ResponseEntity<Category> addCategory(@RequestBody Category category) {
        return ResponseEntity.ok().body(service.insertCategory(category));
    }

    @DeleteMapping("categories")
    ResponseEntity<Category> deleteCategory(@RequestParam(value = "id") int id) {
        return ResponseEntity.ok().body(service.deleteCategory(id));
    }

}
