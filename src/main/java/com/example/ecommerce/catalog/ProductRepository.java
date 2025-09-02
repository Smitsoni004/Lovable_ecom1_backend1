package com.example.ecommerce.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, PagingAndSortingRepository<Product, Long> {
    List<Product> findByCategory_Name(String name);
    List<Product> findByNameContainingIgnoreCase(String q);
}
