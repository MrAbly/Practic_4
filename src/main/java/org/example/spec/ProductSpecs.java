package org.example.spec;

import org.example.model.Product;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

public class ProductSpecs {
    public static Specification<Product> byCategoryId(Long categoryId) {
        return (root, q, cb) -> categoryId == null ? null : cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Product> priceGte(BigDecimal min) {
        return (root, q, cb) -> min == null ? null : cb.greaterThanOrEqualTo(root.get("price"), min);
    }

    public static Specification<Product> priceLte(BigDecimal max) {
        return (root, q, cb) -> max == null ? null : cb.lessThanOrEqualTo(root.get("price"), max);
    }

    public static Specification<Product> nameLike(String qStr) {
        return (root, q, cb) -> (qStr == null || qStr.trim().isEmpty()) ? null :
                cb.like(cb.lower(root.get("name")), "%" + qStr.toLowerCase().trim() + "%");
    }
}
