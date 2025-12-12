package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.clothing.model.Wishlist;

import lombok.Data;

@Data
public class WishlistResponse extends CommonApiResponse {

	private List<Wishlist> wishlist = new ArrayList();

}
