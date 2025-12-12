package com.ecommerce.clothing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.clothing.dto.AddToCartRequest;
import com.ecommerce.clothing.dto.CartResponse;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.dto.GuestCartAddRequest;
import com.ecommerce.clothing.resource.CartResource;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
@RequestMapping("api/user/")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

	@Autowired
	private CartResource cartResource;

	@PostMapping("cart/add")
	public ResponseEntity<CommonApiResponse> add(@RequestBody AddToCartRequest addToCartRequest) {
		return this.cartResource.add(addToCartRequest);
	}
	
	@PostMapping("guest/cart/add")
	public ResponseEntity<CommonApiResponse> add(@RequestBody GuestCartAddRequest addToCartRequest) {
		return this.cartResource.guestCartAdd(addToCartRequest);
	}

	@GetMapping("mycart")
	public ResponseEntity<CartResponse> getMyCart(@RequestParam("userId") int userId) throws JsonProcessingException {
		return this.cartResource.getMyCart(userId);
	}
	
	@GetMapping("cart/quantity/increment")
	public ResponseEntity<CartResponse> incrementCartQuantity(@RequestParam("userId") int userId, @RequestParam("cartId") int cartId) throws JsonProcessingException {
		return this.cartResource.incrementCartQuantity(userId, cartId);
	}
	
	@GetMapping("cart/quantity/decrement")
	public ResponseEntity<CartResponse> decrementCartQuantity(@RequestParam("userId") int userId, @RequestParam("cartId") int cartId) throws JsonProcessingException {
		return this.cartResource.decrementCartQuantity(userId, cartId);
	}

	@GetMapping("mycart/remove")
	public ResponseEntity<CommonApiResponse> removeCartItem(@RequestParam("cartId") int cartId)
			throws JsonProcessingException {

		return this.cartResource.removeCartItem(cartId);
	}

}
