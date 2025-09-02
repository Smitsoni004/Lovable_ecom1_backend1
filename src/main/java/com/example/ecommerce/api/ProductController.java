package com.example.ecommerce.api;

import com.example.ecommerce.api.dto.ProductRequest;
import com.example.ecommerce.catalog.Product;
import com.example.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Page<Product> list(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "12") int size) {
        return productService.list(page, size);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return productService.get(id); }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) { return productService.search(q); }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Product create(@Validated @RequestBody ProductRequest req) {
        return productService.upsert(req.getName(), req.getCategory(), req.getBrand(),
                req.getDescription(), req.getImageUrl(), req.getPrice(), req.getStock());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
