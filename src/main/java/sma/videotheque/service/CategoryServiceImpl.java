package sma.videotheque.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import sma.videotheque.model.Category;
import sma.videotheque.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;


@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    CategoryRepository repository;

    @Override
    public Optional<Category> findById(int id) {
        return repository.findById(id);
    }
    @Override
    public Optional<List<Category>> findByName(String name) {
        return repository.findByNameIgnoreCaseContaining(name);
    }

    @Override
    public List<Category> findAll() {
            return repository.findAll();
    }

    @Override
    public Category insertCategory(Category category) {
        return repository.save(category);
    }

    @Override
    public Category updateCategory(int id, Category category) {
        Optional<Category> oldCategory = repository.findById(id);
        if(oldCategory.isPresent()){
            return repository.save(category);
        }
        return null;
    }


    @Override
    public Category deleteCategory(int id) {
        return null;
    }

}
