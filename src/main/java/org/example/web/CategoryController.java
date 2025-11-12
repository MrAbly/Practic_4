package org.example.web;

import org.example.model.Category;
import org.example.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    // 🟢 Показати всі категорії
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", service.findAll());
        model.addAttribute("category", new Category());
        return "categories";
    }

    // 🟢 Додати нову категорію
    @PostMapping
    public String addCategory(@ModelAttribute Category category) {
        service.save(category);
        return "redirect:/categories";
    }

    // 🟢 Показати форму редагування
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Category category = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category ID"));
        model.addAttribute("category", category);
        return "category-form";
    }

    // 🟢 Оновити категорію
    @PostMapping("/update")
    public String updateCategory(@ModelAttribute Category category) {
        service.save(category);
        return "redirect:/categories";
    }

    // 🟢 Видалити категорію
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        service.deleteById(id);
        return "redirect:/categories";
    }
}
