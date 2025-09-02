package com.example.ecommerce.cart;

import com.example.ecommerce.catalog.Product;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class CartItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	private Cart cart;

	@ManyToOne
	private Product product;

	private Integer quantity;
}
