package sma.videotheque.service;

import sma.videotheque.model.Actor;
import sma.videotheque.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Optional<Category> findById(int id);
    Optional<Category> findByName(String name);

    Category insertActor(Category category);
    Category updateActor(int id,Category category);
    Category deleteActor(int id);
}
