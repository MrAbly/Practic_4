package org.example.web;

import org.example.model.Product;
import org.example.model.Category;
import org.example.service.ProductService;
import org.example.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // 🟢 Показати всі продукти
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        return "products";
    }

    // 🟢 Форма додавання нового продукту
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        return "product-form";
    }

    // 🟢 Збереження продукту (новий або оновлений)
    @PostMapping
    public String saveProduct(@ModelAttribute Product product) {
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            // Отримуємо повну категорію з бази по ID
            Category category = categoryService.findById(product.getCategory().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid category ID"));
            product.setCategory(category);
        }

        productService.save(product);
        return "redirect:/products";
    }

    // 🟢 Форма редагування продукту
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product ID"));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        return "product-form";
    }

    // 🟢 Видалення продукту
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteById(id);
        return "redirect:/products";
    }
}
