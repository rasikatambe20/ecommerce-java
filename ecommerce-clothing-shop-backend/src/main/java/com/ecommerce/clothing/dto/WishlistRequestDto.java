package com.ecommerce.clothing.dto;

import lombok.Data;

@Data
public class WishlistRequestDto {

	private Integer userId;

	private Integer productId;   // product id here

}
