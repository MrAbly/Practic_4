package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "Price cannot be null")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    private String photo;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // ===== Constructors =====
    public Product() {
    }

    public Product(String name, Double price, String photo, Category category) {
        this.name = name;
        this.price = price;
        this.photo = photo;
        this.category = category;
    }

    // ===== Getters and Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getPhoto() {
        // Якщо поле порожнє або містить лише пробіли — підставляємо випадкове зображення Lorem Picsum
        if (photo == null || photo.trim().isEmpty()) {
            int randomId = (int) (Math.random() * 1000); // випадковий ID для унікального фото
            return "https://picsum.photos/seed/" + randomId + "/300/200";
        }
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // ===== ToString =====
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + (category != null ? category.getName() : "none") +
                '}';
    }
}
