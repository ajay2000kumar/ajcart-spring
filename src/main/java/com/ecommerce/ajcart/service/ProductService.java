package com.ecommerce.ajcart.service;

import com.ecommerce.ajcart.entity.Product;
import com.ecommerce.ajcart.repository.ProductRepository;
import com.ecommerce.ajcart.specification.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.jpa.domain.Specification;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public Map<String,Object> getAllProducts(int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        Page<Product> products = productRepository.findAll(pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("products", products.getContent());
        response.put("totalProducts", products.getTotalElements());
       return response;
    }

    public Product getProductById(Long id){
      return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found with the "+ id));
    }

    public List<Product> searchProducts(String category, Double minPrice, Double maxPrice, String keyword, Double ratings){
        Specification<Product> spec = Specification.allOf();
        if(category != null){
           spec =  spec.and(ProductSpecification.hasCategory(category));
        }
        spec = spec.and(ProductSpecification.HasPriceBetween(minPrice,maxPrice));
        if(keyword != null){
            spec = spec.and(ProductSpecification.hasKeyword(keyword));
        }
        if (ratings != null){
            spec = spec.and(ProductSpecification.ratingGreaterThen(ratings));
        }
        return productRepository.findAll(spec);
    }


}
