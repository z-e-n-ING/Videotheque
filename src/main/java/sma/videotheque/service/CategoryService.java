package sma.videotheque.service;

import sma.videotheque.model.Actor;
import sma.videotheque.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Optional<Category> findById(int id);
    Optional<List<Category>>findByName(String name);
    List<Category> findAll();

    Category insertCategory(Category category);
    Category updateCategory(int id,Category category);
    Category deleteCategory(int id);
}
