package com.ecommerce.clothing.dto;

import lombok.Data;

@Data
public class GuestCart {

	private int productId;

	private int quantity;

	private int categorySizeId;

}
