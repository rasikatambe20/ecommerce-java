package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class GuestWishlistAddRequest {

	private Integer userId;   // send user id here
	
	List<WishlistRequestDto> wishlists = new ArrayList<>();
	
}
