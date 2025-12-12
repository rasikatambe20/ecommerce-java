package com.ecommerce.clothing.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String title;

	@Column(length = 5000)
	private String description;

	private int quantity;

	private int suppliedQuantity;

	private BigDecimal price;

	private String imageName;

	private String imageName2;

	private String imageName3;

	private String imageName4;

	private BigDecimal purchasePrice;

	@ManyToOne
	@JoinColumn(name = "supplier_id")
	private User supplier;

	@ManyToOne
	@JoinColumn(name = "categoryId")
	private Category category;

	private String status;

}
