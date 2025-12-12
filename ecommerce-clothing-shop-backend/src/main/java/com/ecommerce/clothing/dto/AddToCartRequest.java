package com.ecommerce.clothing.dto;

import lombok.Data;

@Data
public class AddToCartRequest {

	private int productId;

	private int quantity;

	private int userId;

	private int categorySizeId;

	public static boolean validateAddToCartRequest(AddToCartRequest request) {
		if (request.getProductId() <= 0 || request.getQuantity() <= 0 || request.getUserId() <= 0
				|| request.getCategorySizeId() <= 0) {
			return false;
		}

		return true;
	}

}
