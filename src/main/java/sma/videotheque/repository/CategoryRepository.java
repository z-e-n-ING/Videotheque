package sma.videotheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sma.videotheque.model.Actor;
import sma.videotheque.model.Category;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    List<Category> findByNameIgnoreCaseContaining(String name);
}
