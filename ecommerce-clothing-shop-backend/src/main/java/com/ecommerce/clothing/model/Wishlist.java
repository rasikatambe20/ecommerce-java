package com.ecommerce.clothing.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "wishlist")
@Data
public class Wishlist {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false)
	private Integer userId;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "product_id", nullable = false)
	private Product product;

	// Store as epoch milliseconds in String format (for consistency with your
	// project)
	@Column(nullable = false)
	private String createdAt;

	@Column(nullable = false)
	private String status; // e.g. "ACTIVE" or "REMOVED"

}
