package com.ecommerce.clothing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.dto.GuestWishlistAddRequest;
import com.ecommerce.clothing.dto.WishlistRequestDto;
import com.ecommerce.clothing.dto.WishlistResponse;
import com.ecommerce.clothing.resource.WishlistResource;

@RestController
@RequestMapping("api/wishlist/")
@CrossOrigin(origins = "http://localhost:3000")
public class WishlistController {

	@Autowired
	private WishlistResource wishlistResource;

	@PostMapping("product/add")
	public ResponseEntity<CommonApiResponse> add(@RequestBody WishlistRequestDto request) {
		return this.wishlistResource.add(request);
	}
	
	@PostMapping("guest/product/add")
	public ResponseEntity<CommonApiResponse> add(@RequestBody GuestWishlistAddRequest request) {
		return this.wishlistResource.guestAdd(request);
	}

	@GetMapping("fetch")
	public ResponseEntity<WishlistResponse> getUserWishlist(@RequestParam("userId") int userId) {
		return this.wishlistResource.getUserWishlist(userId);
	}

	@DeleteMapping("remove")
	public ResponseEntity<CommonApiResponse> removeWishlistItem(@RequestParam("wishlistId") int wishlistId) {

		return this.wishlistResource.removeWishlistItem(wishlistId);
	}

}
