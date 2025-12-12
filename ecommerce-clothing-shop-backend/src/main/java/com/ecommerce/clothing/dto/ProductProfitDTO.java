package com.ecommerce.clothing.dto;

import java.math.BigDecimal;

import com.ecommerce.clothing.model.Product;

import lombok.Data;

@Data
public class ProductProfitDTO {

	private Product product;
	private Long totalSold;
	private BigDecimal totalProfit;

	public ProductProfitDTO(Product product, Long totalSold, BigDecimal totalProfit) {
		super();
		this.product = product;
		this.totalSold = totalSold;
		this.totalProfit = totalProfit;
	}

	public ProductProfitDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

}
