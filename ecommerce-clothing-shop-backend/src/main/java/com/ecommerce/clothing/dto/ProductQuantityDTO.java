package com.ecommerce.clothing.dto;

import com.ecommerce.clothing.model.Product;

import lombok.Data;

@Data
public class ProductQuantityDTO {

	private Product product;

	private Long totalSold;

	public ProductQuantityDTO() {
		super();
	}

	// If using a custom constructor, it might look like this
	public ProductQuantityDTO(Product product, Long totalSold) {
		this.product = product;
		this.totalSold = totalSold;
	}

}
