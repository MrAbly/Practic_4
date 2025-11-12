package org.example.service;

import org.example.model.Category;
import org.example.repo.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // 🟢 Отримати всі категорії
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    // 🟢 Знайти категорію по ID
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }

    // 🟢 Зберегти або оновити категорію
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    // 🟢 Видалити категорію по ID
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }
}
