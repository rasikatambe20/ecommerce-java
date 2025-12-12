package com.ecommerce.clothing.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CartDataResponse {

	private int cartId;

	private int productId;

	private String productName;

	private String productDescription;

	private String productImage;
	
	private BigDecimal price;

	private int quantity;

	private String size;

	private int categoryId;
	
}
