package com.example.ecommerce.service;

import com.example.ecommerce.catalog.Category;
import com.example.ecommerce.catalog.CategoryRepository;
import com.example.ecommerce.catalog.Product;
import com.example.ecommerce.catalog.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Page<Product> list(int page, int size) {
        return productRepository.findAll(PageRequest.of(page, size));
    }

    public Product get(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    public List<Product> search(String q) {
        return productRepository.findByNameContainingIgnoreCase(q);
    }

    @Transactional
    public Product upsert(String name, String categoryName, String brand, String desc, String image, Double price, Integer stock) {
        Category category = categoryRepository.findByName(categoryName)
                .orElseGet(() -> categoryRepository.save(Category.builder().name(categoryName).build()));
        Product p = Product.builder()
                .name(name).category(category).brand(brand).description(desc).imageUrl(image)
                .price(price).stock(stock)
                .build();
        return productRepository.save(p);
    }

    public void delete(Long id) { productRepository.deleteById(id); }
}
