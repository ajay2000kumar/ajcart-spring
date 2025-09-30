package com.ecommerce.ajcart.specification;

import com.ecommerce.ajcart.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
    public static Specification<Product> hasCategory(String category){
       return (root, query, cb) -> category == null ? null : cb.equal(root.get("category"),category);
    }

    public static Specification<Product> HasPriceBetween(Double minPrice, Double maxPrice) {
        return (root, query, cb) -> {
            if(minPrice == null && maxPrice == null) {
                return null;
            } else if (minPrice == null){
                return cb.lessThanOrEqualTo(root.get("price"),maxPrice);
            } else if (maxPrice == null) {
                return cb.greaterThanOrEqualTo(root.get("price"),minPrice);
            } else {
               return cb.between(root.get("price"),minPrice,maxPrice);
            }
        };
    };

    public static Specification<Product> hasKeyword(String keyword){
        return (root, query, cb) -> {
            if(keyword == null || keyword.isEmpty() || keyword == "") return null;
           return cb.or(
                    cb.like(root.get("name"),"%"+keyword.toLowerCase()+"%"),
                    cb.like(root.get("description"),"%"+keyword.toLowerCase()+"%")
            );
        };
    }

    public static Specification<Product> ratingGreaterThen(Double ratings){
        return (root, query, cb) -> {
            return  cb.greaterThanOrEqualTo(root.get("ratings"),ratings);
        };
    }
}
