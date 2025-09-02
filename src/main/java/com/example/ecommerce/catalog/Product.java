package com.example.ecommerce.catalog;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    private Category category;

    private String brand;

    @Column(length = 2000)
    private String description;

    private String imageUrl;

    private Double price;

    private Integer stock;
}
